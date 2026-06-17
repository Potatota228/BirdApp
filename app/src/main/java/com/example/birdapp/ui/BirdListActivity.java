package com.example.birdapp.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.adapter.BirdAdapter;
import com.example.birdapp.model.Bird;
import com.example.birdapp.util.BirdDataLoader;

import java.util.List;

public class BirdListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bird_list);

        List<Bird> birds = BirdDataLoader.loadAll(this);

        RecyclerView recyclerView = findViewById(R.id.recyclerBirds);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new BirdAdapter(this, birds, bird -> {
            Intent intent = new Intent(this, BirdDetailActivity.class);
            intent.putExtra("bird_id", bird.getId());
            startActivity(intent);
        }));
    }
}