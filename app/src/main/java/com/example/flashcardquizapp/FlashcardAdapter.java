package com.example.flashcardquizapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class FlashcardAdapter extends RecyclerView.Adapter<FlashcardAdapter.CardViewHolder> {

    public interface OnEditClickListener {
        void onEditClick(int position);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    private final OnEditClickListener onEditClick;
    private final OnDeleteClickListener onDeleteClick;

    public FlashcardAdapter(OnEditClickListener onEditClick, OnDeleteClickListener onDeleteClick) {
        this.onEditClick = onEditClick;
        this.onDeleteClick = onDeleteClick;
    }

    public static class CardViewHolder extends RecyclerView.ViewHolder {
        TextView tvQuestionPreview;
        Button btnEdit, btnDelete;

        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            tvQuestionPreview = itemView.findViewById(R.id.tvQuestionPreview);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_flashcard, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        Flashcard card = FlashcardData.cardList.get(position);
        holder.tvQuestionPreview.setText(card.getQuestion());
        holder.btnEdit.setOnClickListener(v -> onEditClick.onEditClick(position));
        holder.btnDelete.setOnClickListener(v -> onDeleteClick.onDeleteClick(position));
    }

    @Override
    public int getItemCount() {
        return FlashcardData.cardList.size();
    }
}