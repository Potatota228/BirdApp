package com.example.birdapp.ui;

import java.io.File;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.birdapp.R;
import com.example.birdapp.model.Bird;
import com.example.birdapp.model.Note;
import com.example.birdapp.repository.AuthRepository;
import com.example.birdapp.repository.NoteRepository;
import com.example.birdapp.util.BirdDataLoader;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NewNoteActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteBird;
    private EditText etComment;
    private TextView tvSelectedLocation;
    private MapView mapView;
    private GeoPoint selectedLocation;
    private List<Bird> birds;
    private NoteRepository noteRepository;
    private AuthRepository authRepository;

    private static final GeoPoint MOSCOW = new GeoPoint(55.7558, 37.6173);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_new_note);

        noteRepository = new NoteRepository();
        authRepository = new AuthRepository();

        autoCompleteBird = findViewById(R.id.autoCompleteBird);
        etComment = findViewById(R.id.etComment);
        tvSelectedLocation = findViewById(R.id.tvSelectedLocation);
        Button btnSave = findViewById(R.id.btnSaveNote);
        mapView = findViewById(R.id.mapView);

        birds = BirdDataLoader.loadAll(this);
        List<String> birdNames = new ArrayList<>();
        for (Bird b : birds) {
            birdNames.add(b.getNameRu());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                birdNames
        );
        autoCompleteBird.setAdapter(adapter);
        autoCompleteBird.setThreshold(1);
        setupMap();

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void setupMap() {
        Configuration.getInstance().setUserAgentValue(getPackageName());

        File osmdroidBasePath = new File(getCacheDir(), "osmdroid");
        File osmdroidTileCache = new File(osmdroidBasePath, "tiles");
        osmdroidBasePath.mkdirs();
        osmdroidTileCache.mkdirs();

        Configuration.getInstance().setOsmdroidBasePath(osmdroidBasePath);
        Configuration.getInstance().setOsmdroidTileCache(osmdroidTileCache);
        Configuration.getInstance().load(this,
                androidx.preference.PreferenceManager.getDefaultSharedPreferences(this));

        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(10.0);
        mapView.getController().setCenter(MOSCOW);

        mapView.getOverlays().add(new org.osmdroid.views.overlay.MapEventsOverlay(
                new org.osmdroid.events.MapEventsReceiver() {
                    @Override
                    public boolean singleTapConfirmedHelper(GeoPoint p) {
                        selectedLocation = p;
                        mapView.getOverlays().removeIf(o -> o instanceof Marker);
                        Marker marker = new Marker(mapView);
                        marker.setPosition(p);
                        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                        mapView.getOverlays().add(marker);
                        mapView.invalidate();
                        tvSelectedLocation.setText(String.format(Locale.getDefault(),
                                "📍 %.4f, %.4f", p.getLatitude(), p.getLongitude()));
                        return true;
                    }

                    @Override
                    public boolean longPressHelper(GeoPoint p) {
                        return false;
                    }
                }
        ));
    }
    private void saveNote() {
        String birdName = autoCompleteBird.getText().toString().trim();

        if (birdName.isEmpty()) {
            Toast.makeText(this,
                    "Введите название птицы", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean validBird = false;
        for (Bird b : birds) {
            if (b.getNameRu().equals(birdName)) {
                validBird = true;
                break;
            }
        }
        if (!validBird) {
            Toast.makeText(this,
                    "Выберите птицу из списка", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedLocation == null) {
            Toast.makeText(this,
                    "Выберите место на карте", Toast.LENGTH_SHORT).show();
            return;
        }

        String comment = etComment.getText().toString().trim();
        String uid = authRepository.getCurrentUser().getUid();
        String email = authRepository.getCurrentUser().getEmail();

        Note note = new Note(uid, email, birdName, comment,
                selectedLocation.getLatitude(), selectedLocation.getLongitude());

        noteRepository.saveNote(note,
                () -> {
                    Toast.makeText(this,
                            "Заметка сохранена!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(this,
                        "Ошибка: " + error, Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }
}