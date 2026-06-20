package com.example.flashcardquizapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ManageCardsActivity extends AppCompatActivity {

    private FlashcardAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_cards);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        adapter = new FlashcardAdapter(
                this::showAddEditDialog,
                this::deleteCard
        );

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> showAddEditDialog(-1));
    }

    private void showAddEditDialog(int editPosition) {
        View dialogView = LayoutInflater.from(this)
                .inflate(R.layout.dialog_add_edit_card, null);
        EditText etQuestion = dialogView.findViewById(R.id.etQuestion);
        EditText etAnswer = dialogView.findViewById(R.id.etAnswer);

        boolean isEditing = editPosition != -1;

        if (isEditing) {
            Flashcard existingCard = FlashcardData.cardList.get(editPosition);
            etQuestion.setText(existingCard.getQuestion());
            etAnswer.setText(existingCard.getAnswer());
        }

        new AlertDialog.Builder(this)
                .setTitle(isEditing ? "Edit Card" : "Add Card")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String question = etQuestion.getText().toString().trim();
                    String answer = etAnswer.getText().toString().trim();

                    if (question.isEmpty() || answer.isEmpty()) {
                        Toast.makeText(this, "Please fill both fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (isEditing) {
                        FlashcardData.cardList.set(editPosition, new Flashcard(question, answer));
                    } else {
                        FlashcardData.cardList.add(new Flashcard(question, answer));
                    }
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteCard(int position) {
        FlashcardData.cardList.remove(position);
        adapter.notifyDataSetChanged();
    }
}