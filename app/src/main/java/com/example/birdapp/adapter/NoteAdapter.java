package com.example.birdapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.model.Note;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private final List<Note> notes;
    private final OnPublishClickListener listener;

    public interface OnPublishClickListener {
        void onPublishClick(Note note);
    }

    public NoteAdapter(List<Note> notes, OnPublishClickListener listener) {
        this.notes = notes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notes.get(position);

        holder.tvBirdName.setText(note.getBirdName());
        holder.tvComment.setText(note.getComment().isEmpty()
                ? "Без комментария" : note.getComment());
        holder.tvLocation.setText(String.format(Locale.getDefault(),
                "📍 %.4f, %.4f", note.getLatitude(), note.getLongitude()));

        if (note.getTimestamp() != null) {
            Date date = note.getTimestamp().toDate();
            SimpleDateFormat sdf = new SimpleDateFormat(
                    "dd.MM.yyyy HH:mm", Locale.getDefault());
            holder.tvDate.setText(sdf.format(date));
        }

        if (note.isPublished()) {
            holder.btnPublish.setText("Опубликовано ✓");
            holder.btnPublish.setEnabled(false);
        } else {
            holder.btnPublish.setText("Опубликовать");
            holder.btnPublish.setEnabled(true);
            holder.btnPublish.setOnClickListener(v -> listener.onPublishClick(note));
        }
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvBirdName, tvComment, tvLocation, tvDate;
        Button btnPublish;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBirdName = itemView.findViewById(R.id.tvNoteBirdName);
            tvComment = itemView.findViewById(R.id.tvNoteComment);
            tvLocation = itemView.findViewById(R.id.tvNoteLocation);
            tvDate = itemView.findViewById(R.id.tvNoteDate);
            btnPublish = itemView.findViewById(R.id.btnPublish);
        }
    }
}