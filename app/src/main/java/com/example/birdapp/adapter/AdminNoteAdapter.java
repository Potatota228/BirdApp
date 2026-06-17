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

public class AdminNoteAdapter extends RecyclerView.Adapter<AdminNoteAdapter.AdminViewHolder> {

    private final List<Note> notes;
    private final OnDeleteClickListener listener;

    public interface OnDeleteClickListener {
        void onDeleteClick(Note note, int position);
    }

    public AdminNoteAdapter(List<Note> notes, OnDeleteClickListener listener) {
        this.notes = notes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AdminViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_admin_note, parent, false);
        return new AdminViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminViewHolder holder, int position) {
        Note note = notes.get(position);

        holder.tvBirdName.setText(note.getBirdName());
        holder.tvUserEmail.setText("👤 " + note.getUserEmail());
        holder.tvComment.setText(note.getComment().isEmpty()
                ? "Без комментария" : note.getComment());

        if (note.getTimestamp() != null) {
            Date date = note.getTimestamp().toDate();
            SimpleDateFormat sdf = new SimpleDateFormat(
                    "dd.MM.yyyy HH:mm", Locale.getDefault());
            holder.tvDate.setText(sdf.format(date));
        }

        holder.btnDelete.setOnClickListener(v ->
                listener.onDeleteClick(note, position)
        );
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    public void removeItem(int position) {
        notes.remove(position);
        notifyItemRemoved(position);
    }

    static class AdminViewHolder extends RecyclerView.ViewHolder {
        TextView tvBirdName, tvUserEmail, tvComment, tvDate;
        Button btnDelete;

        AdminViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBirdName = itemView.findViewById(R.id.tvAdminBirdName);
            tvUserEmail = itemView.findViewById(R.id.tvAdminUserEmail);
            tvComment = itemView.findViewById(R.id.tvAdminComment);
            tvDate = itemView.findViewById(R.id.tvAdminDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}