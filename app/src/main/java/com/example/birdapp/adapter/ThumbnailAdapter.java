package com.example.birdapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.birdapp.R;
import com.example.birdapp.model.BirdPhoto;

import java.util.List;

public class ThumbnailAdapter extends RecyclerView.Adapter<ThumbnailAdapter.ThumbnailViewHolder> {

    private final Context context;
    private final List<BirdPhoto> photos;
    private int selectedPosition = 0;
    private final OnThumbnailClickListener listener;

    public interface OnThumbnailClickListener {
        void onThumbnailClick(int position);
    }

    public ThumbnailAdapter(Context context, List<BirdPhoto> photos,
                            OnThumbnailClickListener listener) {
        this.context = context;
        this.photos = photos;
        this.listener = listener;
    }

    public void setSelectedPosition(int position) {
        int previous = selectedPosition;
        selectedPosition = position;
        notifyItemChanged(previous);
        notifyItemChanged(selectedPosition);
    }

    @NonNull
    @Override
    public ThumbnailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_thumbnail, parent, false);
        return new ThumbnailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ThumbnailViewHolder holder, int position) {
        BirdPhoto photo = photos.get(position);

        int resId = context.getResources().getIdentifier(
                photo.getFilename(), "drawable", context.getPackageName()
        );
        if (resId != 0) {
            holder.imageView.setImageResource(resId);
        } else {
            holder.imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        // выделяем выбранное фото
        if (position == selectedPosition) {
            holder.imageView.setScaleY(1.2f);
            holder.imageView.setScaleX(1.2f);
            holder.imageView.setAlpha(1.0f);
        } else {
            holder.imageView.setScaleY(0.85f);
            holder.imageView.setScaleX(0.85f);
            holder.imageView.setAlpha(0.6f);
        }

        holder.itemView.setOnClickListener(v -> listener.onThumbnailClick(position));
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }

    static class ThumbnailViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        ThumbnailViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ivThumbnail);
        }
    }
}