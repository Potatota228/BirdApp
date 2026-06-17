package com.example.birdapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.birdapp.R;
import com.example.birdapp.repository.AuthRepository;

public class MainActivity extends AppCompatActivity {

    private AuthRepository authRepository;
    private View btnAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        authRepository = new AuthRepository();

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        View btnBirdList = findViewById(R.id.btnBirdList);
        View btnMyNotes = findViewById(R.id.btnMyNotes);
        View btnCommunity = findViewById(R.id.btnCommunity);
        btnAdmin = findViewById(R.id.btnAdmin);
        Button btnLogout = findViewById(R.id.btnLogout);

        String email = authRepository.getCurrentUser().getEmail();
        tvWelcome.setText("Привет, " + email + "!");

        btnBirdList.setOnClickListener(v ->
                startActivity(new Intent(this, BirdListActivity.class))
        );

        btnMyNotes.setOnClickListener(v ->
                startActivity(new Intent(this, NotesActivity.class))
        );

        btnCommunity.setOnClickListener(v ->
                startActivity(new Intent(this, CommunityFeedActivity.class))
        );

        btnAdmin.setOnClickListener(v -> {
            android.app.AlertDialog.Builder builder =
                    new android.app.AlertDialog.Builder(this);
            builder.setTitle("Режим администратора");
            builder.setMessage("Введите пароль:");

            final android.widget.EditText input = new android.widget.EditText(this);
            input.setInputType(android.text.InputType.TYPE_CLASS_TEXT |
                    android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            builder.setView(input);

            builder.setPositiveButton("Войти", (dialog, which) -> {
                String password = input.getText().toString();
                if (password.equals("1234")) {
                    startActivity(new Intent(this, AdminActivity.class));
                } else {
                    Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show();
                }
            });
            builder.setNegativeButton("Отмена", null);
            builder.show();
        });

        btnLogout.setOnClickListener(v -> {
            authRepository.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        loadUserProfile();
    }

    private void loadUserProfile() {
        String uid = authRepository.getCurrentUser().getUid();
        authRepository.getUserProfile(uid,
                profile -> {
                    if (profile.isAdmin()) {
                        findViewById(R.id.cardAdmin).setVisibility(View.VISIBLE);
                    }
                },
                error -> {}
        );
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (authRepository.getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }
    }
}