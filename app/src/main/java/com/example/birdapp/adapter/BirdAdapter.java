package com.example.birdapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.model.Bird;

import java.util.List;

public class BirdAdapter extends RecyclerView.Adapter<BirdAdapter.BirdViewHolder> {

    private final List<Bird> birds;
    private final Context context;
    private final OnBirdClickListener listener;

    public interface OnBirdClickListener {
        void onBirdClick(Bird bird);
    }

    public BirdAdapter(Context context, List<Bird> birds, OnBirdClickListener listener) {
        this.context = context;
        this.birds = birds;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BirdViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_bird, parent, false);
        return new BirdViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BirdViewHolder holder, int position) {
        Bird bird = birds.get(position);
        holder.tvBirdName.setText(bird.getNameRu());
        holder.tvBirdLatin.setText(bird.getNameLatin());

        if (bird.getPhotos() != null && !bird.getPhotos().isEmpty()) {
            int resId = context.getResources().getIdentifier(
                    bird.getPhotos().get(0).getFilename(), "drawable", context.getPackageName()
            );
            if (resId != 0) {
                holder.ivBirdPreview.setImageResource(resId);
            } else {
                holder.ivBirdPreview.setImageResource(
                        android.R.drawable.ic_menu_gallery
                );
            }
        }

        holder.itemView.setOnClickListener(v -> listener.onBirdClick(bird));
    }

    @Override
    public int getItemCount() {
        return birds.size();
    }

    static class BirdViewHolder extends RecyclerView.ViewHolder {
        ImageView ivBirdPreview;
        TextView tvBirdName, tvBirdLatin;

        BirdViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBirdPreview = itemView.findViewById(R.id.ivBirdPreview);
            tvBirdName = itemView.findViewById(R.id.tvBirdName);
            tvBirdLatin = itemView.findViewById(R.id.tvBirdLatin);
        }
    }
}