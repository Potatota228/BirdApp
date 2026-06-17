package com.example.birdapp.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.adapter.FeedAdapter;
import com.example.birdapp.repository.NoteRepository;

public class CommunityFeedActivity extends AppCompatActivity {

    private NoteRepository noteRepository;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_community_feed);

        noteRepository = new NoteRepository();

        recyclerView = findViewById(R.id.recyclerFeed);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadFeed();
    }

    private void loadFeed() {
        noteRepository.getPublishedNotes(
                notes -> {
                    FeedAdapter adapter = new FeedAdapter(notes);
                    recyclerView.setAdapter(adapter);
                },
                error -> Toast.makeText(this,
                        "Ошибка загрузки: " + error, Toast.LENGTH_SHORT).show()
        );
    }
}