package com.example.birdapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.model.Note;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FeedAdapter extends RecyclerView.Adapter<FeedAdapter.FeedViewHolder> {

    private final List<Note> notes;

    public FeedAdapter(List<Note> notes) {
        this.notes = notes;
    }

    @NonNull
    @Override
    public FeedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_feed, parent, false);
        return new FeedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedViewHolder holder, int position) {
        Note note = notes.get(position);

        holder.tvBirdName.setText(note.getBirdName());
        holder.tvUserEmail.setText("👤 " + note.getUserEmail());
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
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class FeedViewHolder extends RecyclerView.ViewHolder {
        TextView tvBirdName, tvUserEmail, tvComment, tvLocation, tvDate;

        FeedViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBirdName = itemView.findViewById(R.id.tvFeedBirdName);
            tvUserEmail = itemView.findViewById(R.id.tvFeedUserEmail);
            tvComment = itemView.findViewById(R.id.tvFeedComment);
            tvLocation = itemView.findViewById(R.id.tvFeedLocation);
            tvDate = itemView.findViewById(R.id.tvFeedDate);
        }
    }
}