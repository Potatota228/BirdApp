package com.example.birdapp.ui;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.birdapp.R;
import com.example.birdapp.adapter.PhotoPagerAdapter;
import com.example.birdapp.adapter.ThumbnailAdapter;
import com.example.birdapp.model.Bird;
import com.example.birdapp.util.BirdDataLoader;

import java.util.List;

public class BirdDetailActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;
    private Button btnSound;
    private ViewPager2 viewPager;
    private ThumbnailAdapter thumbnailAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bird_detail);

        String birdId = getIntent().getStringExtra("bird_id");
        List<Bird> birds = BirdDataLoader.loadAll(this);

        final Bird[] birdHolder = {null};
        for (Bird b : birds) {
            if (b.getId().equals(birdId)) {
                birdHolder[0]= b;
                break;
            }
        }

        if (birdHolder[0]== null) {
            finish();
            return;
        }

        TextView tvName = findViewById(R.id.tvBirdName);
        TextView tvLatin = findViewById(R.id.tvBirdLatin);
        TextView tvDescription = findViewById(R.id.tvDescription);
        TextView tvHabitat = findViewById(R.id.tvHabitat);
        TextView tvSeason = findViewById(R.id.tvSeason);
        TextView tvBehavior = findViewById(R.id.tvBehavior);
        TextView tvHumanRelation = findViewById(R.id.tvHumanRelation);
        TextView tvInterestingFacts = findViewById(R.id.tvInterestingFacts);
        viewPager = findViewById(R.id.viewPagerPhotos);
        btnSound = findViewById(R.id.btnSound);
        ImageButton btnPrev = findViewById(R.id.btnPhotoPrev);
        ImageButton btnNext = findViewById(R.id.btnPhotoNext);
        RecyclerView recyclerThumbnails = findViewById(R.id.recyclerThumbnails);

        tvName.setText(birdHolder[0].getNameRu());
        tvLatin.setText(birdHolder[0].getNameLatin());
        tvDescription.setText(birdHolder[0].getDescription());
        tvHabitat.setText(birdHolder[0].getHabitat());
        tvSeason.setText(birdHolder[0].getSeason());
        tvBehavior.setText(birdHolder[0].getBehavior());
        tvHumanRelation.setText(birdHolder[0].getHumanRelation());
        tvInterestingFacts.setText(birdHolder[0].getInterestingFacts());

        PhotoPagerAdapter pagerAdapter =
                new PhotoPagerAdapter(this, birdHolder[0].getPhotos());
        viewPager.setAdapter(pagerAdapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false);
        recyclerThumbnails.setLayoutManager(layoutManager);
        thumbnailAdapter = new ThumbnailAdapter(this, birdHolder[0].getPhotos(),
                position -> viewPager.setCurrentItem(position, true)
        );
        recyclerThumbnails.setAdapter(thumbnailAdapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                thumbnailAdapter.setSelectedPosition(position);
                recyclerThumbnails.smoothScrollToPosition(position);
            }
        });

        btnPrev.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current > 0) {
                viewPager.setCurrentItem(current - 1, true);
            }
        });

        btnNext.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current < birdHolder[0].getPhotos().size() - 1) {
                viewPager.setCurrentItem(current + 1, true);
            }
        });

        final String soundFile = birdHolder[0].getSoundFile();
        btnSound.setOnClickListener(v -> toggleSound(soundFile));
    }

    private void toggleSound(String soundFile) {
        if (isPlaying) {
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
            isPlaying = false;
            btnSound.setText("▶ Слушать голос");
        } else {
            if (mediaPlayer == null) {
                int resId = getResources().getIdentifier(
                        soundFile, "raw", getPackageName()
                );
                if (resId == 0) return;
                mediaPlayer = MediaPlayer.create(this, resId);
                mediaPlayer.setOnCompletionListener(mp -> {
                    isPlaying = false;
                    btnSound.setText("▶ Слушать голос");
                });
            }
            mediaPlayer.start();
            isPlaying = true;
            btnSound.setText("⏸ Остановить");
        }
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }
}