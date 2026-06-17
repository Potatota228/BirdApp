package com.example.birdapp.repository;

import com.example.birdapp.model.UserProfile;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AuthRepository {

    private final FirebaseAuth auth;
    private final FirebaseFirestore db;

    public AuthRepository() {
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
    }

    public void register(String email, String password,
                         OnSuccessListener onSuccess, OnErrorListener onError) {
        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    String uid = authResult.getUser().getUid();
                    Map<String, Object> profile = new HashMap<>();
                    profile.put("userId", uid);
                    profile.put("email", email);
                    profile.put("isAdmin", false);
                    db.collection("users").document(uid).set(profile)
                            .addOnSuccessListener(unused -> onSuccess.onSuccess())
                            .addOnFailureListener(e -> onError.onError(e.getMessage()));
                })
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void login(String email, String password,
                      OnSuccessListener onSuccess, OnErrorListener onError) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> onSuccess.onSuccess())
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void getUserProfile(String uid,
                               OnProfileListener onProfile, OnErrorListener onError) {
        db.collection("users").document(uid).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        UserProfile profile = doc.toObject(UserProfile.class);
                        onProfile.onProfile(profile);
                    } else {
                        onError.onError("Профиль не найден");
                    }
                })
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public FirebaseUser getCurrentUser() {
        return auth.getCurrentUser();
    }

    public void logout() {
        auth.signOut();
    }

    public interface OnSuccessListener {
        void onSuccess();
    }

    public interface OnErrorListener {
        void onError(String message);
    }

    public interface OnProfileListener {
        void onProfile(UserProfile profile);
    }
}