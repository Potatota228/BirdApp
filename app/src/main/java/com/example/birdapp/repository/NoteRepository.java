package com.example.birdapp.repository;

import com.example.birdapp.model.Note;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NoteRepository {

    private final FirebaseFirestore db;

    public NoteRepository() {
        db = FirebaseFirestore.getInstance();
    }

    public void saveNote(Note note, OnSuccessListener onSuccess, OnErrorListener onError) {
        Map<String, Object> data = new HashMap<>();
        data.put("userId", note.getUserId());
        data.put("userEmail", note.getUserEmail());
        data.put("birdName", note.getBirdName());
        data.put("comment", note.getComment());
        data.put("latitude", note.getLatitude());
        data.put("longitude", note.getLongitude());
        data.put("isPublished", false);
        data.put("timestamp", Timestamp.now());

        db.collection("notes").add(data)
                .addOnSuccessListener(ref -> onSuccess.onSuccess())
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void getUserNotes(String userId,
                             OnNotesListener onNotes, OnErrorListener onError) {
        db.collection("notes")
                .whereEqualTo("userId", userId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(query -> {
                    List<Note> notes = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : query) {
                        Note note = doc.toObject(Note.class);
                        note.setNoteId(doc.getId());
                        notes.add(note);
                    }
                    onNotes.onNotes(notes);
                })
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void getPublishedNotes(OnNotesListener onNotes, OnErrorListener onError) {
        db.collection("notes")
                .whereEqualTo("isPublished", true)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(query -> {
                    List<Note> notes = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : query) {
                        Note note = doc.toObject(Note.class);
                        note.setNoteId(doc.getId());
                        notes.add(note);
                    }
                    onNotes.onNotes(notes);
                })
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void publishNote(String noteId,
                            OnSuccessListener onSuccess, OnErrorListener onError) {
        db.collection("notes").document(noteId)
                .update("isPublished", true)
                .addOnSuccessListener(unused -> onSuccess.onSuccess())
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public void deleteNote(String noteId,
                           OnSuccessListener onSuccess, OnErrorListener onError) {
        db.collection("notes").document(noteId)
                .delete()
                .addOnSuccessListener(unused -> onSuccess.onSuccess())
                .addOnFailureListener(e -> onError.onError(e.getMessage()));
    }

    public interface OnSuccessListener {
        void onSuccess();
    }

    public interface OnErrorListener {
        void onError(String message);
    }

    public interface OnNotesListener {
        void onNotes(List<Note> notes);
    }
}