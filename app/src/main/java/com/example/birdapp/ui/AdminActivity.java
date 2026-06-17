package com.example.birdapp.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.adapter.AdminNoteAdapter;
import com.example.birdapp.repository.NoteRepository;

public class AdminActivity extends AppCompatActivity {

    private NoteRepository noteRepository;
    private AdminNoteAdapter adapter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        noteRepository = new NoteRepository();

        recyclerView = findViewById(R.id.recyclerAdmin);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadNotes();
    }

    private void loadNotes() {
        noteRepository.getPublishedNotes(
                notes -> {
                    adapter = new AdminNoteAdapter(notes, (note, position) -> {
                        new AlertDialog.Builder(this)
                                .setTitle("Удалить заметку?")
                                .setMessage("Заметка пользователя " + note.getUserEmail()
                                        + " будет удалена безвозвратно.")
                                .setPositiveButton("Удалить", (dialog, which) -> {
                                    noteRepository.deleteNote(note.getNoteId(),
                                            () -> {
                                                adapter.removeItem(position);
                                                Toast.makeText(this,
                                                        "Заметка удалена", Toast.LENGTH_SHORT).show();
                                            },
                                            error -> Toast.makeText(this,
                                                    "Ошибка: " + error, Toast.LENGTH_SHORT).show()
                                    );
                                })
                                .setNegativeButton("Отмена", null)
                                .show();
                    });
                    recyclerView.setAdapter(adapter);
                },
                error -> Toast.makeText(this,
                        "Ошибка загрузки: " + error, Toast.LENGTH_SHORT).show()
        );
    }
}