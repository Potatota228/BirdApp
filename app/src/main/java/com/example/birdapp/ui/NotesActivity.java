package com.example.birdapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.adapter.NoteAdapter;
import com.example.birdapp.model.Note;
import com.example.birdapp.repository.AuthRepository;
import com.example.birdapp.repository.NoteRepository;

import java.util.List;

public class NotesActivity extends AppCompatActivity {

    private NoteRepository noteRepository;
    private AuthRepository authRepository;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        noteRepository = new NoteRepository();
        authRepository = new AuthRepository();

        recyclerView = findViewById(R.id.recyclerNotes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.btnNewNote).setOnClickListener(v ->
                startActivity(new Intent(this, NewNoteActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        String uid = authRepository.getCurrentUser().getUid();
        noteRepository.getUserNotes(uid,
                notes -> {
                    NoteAdapter adapter = new NoteAdapter(notes, note -> publishNote(note, notes));
                    recyclerView.setAdapter(adapter);
                },
                error -> Toast.makeText(this,
                        "Ошибка загрузки: " + error, Toast.LENGTH_SHORT).show()
        );
    }

    private void publishNote(Note note, List<Note> notes) {
        noteRepository.publishNote(note.getNoteId(),
                () -> {
                    note.setPublished(true);
                    recyclerView.getAdapter().notifyDataSetChanged();
                    Toast.makeText(this, "Опубликовано!", Toast.LENGTH_SHORT).show();
                },
                error -> Toast.makeText(this,
                        "Ошибка публикации: " + error, Toast.LENGTH_SHORT).show()
        );
    }
}