package com.example.flashcardquizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvCardText;
    private Button btnShowAnswer, btnQuizMode;
    private View llQuizOptions;
    private Button btnOption1, btnOption2, btnOption3, btnOption4;

    private int currentIndex = 0;
    private boolean isShowingAnswer = false;
    private boolean isQuizMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCardText = findViewById(R.id.tvCardText);
        btnShowAnswer = findViewById(R.id.btnShowAnswer);
        btnQuizMode = findViewById(R.id.btnQuizMode);
        llQuizOptions = findViewById(R.id.llQuizOptions);
        btnOption1 = findViewById(R.id.btnOption1);
        btnOption2 = findViewById(R.id.btnOption2);
        btnOption3 = findViewById(R.id.btnOption3);
        btnOption4 = findViewById(R.id.btnOption4);

        Button btnNext = findViewById(R.id.btnNext);
        Button btnPrevious = findViewById(R.id.btnPrevious);
        Button btnManageCards = findViewById(R.id.btnManageCards);

        updateCardDisplay();

        btnShowAnswer.setOnClickListener(v -> {
            isShowingAnswer = !isShowingAnswer;
            updateCardDisplay();
        });

        btnQuizMode.setOnClickListener(v -> {
            isQuizMode = !isQuizMode;
            if (isQuizMode) {
                btnQuizMode.setText("Exit Quiz Mode");
                btnShowAnswer.setVisibility(View.GONE);
                llQuizOptions.setVisibility(View.VISIBLE);
                isShowingAnswer = false;
                updateCardDisplay();
                setupQuizOptions();
            } else {
                btnQuizMode.setText("Quiz Mode");
                btnShowAnswer.setVisibility(View.VISIBLE);
                llQuizOptions.setVisibility(View.GONE);
            }
        });

        btnNext.setOnClickListener(v -> {
            if (!FlashcardData.cardList.isEmpty()) {
                currentIndex = (currentIndex + 1) % FlashcardData.cardList.size();
                isShowingAnswer = false;
                updateCardDisplay();
                if (isQuizMode) setupQuizOptions();
            }
        });

        btnPrevious.setOnClickListener(v -> {
            if (!FlashcardData.cardList.isEmpty()) {
                currentIndex = (currentIndex == 0) ? FlashcardData.cardList.size() - 1 : currentIndex - 1;
                isShowingAnswer = false;
                updateCardDisplay();
                if (isQuizMode) setupQuizOptions();
            }
        });

        btnManageCards.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ManageCardsActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (currentIndex >= FlashcardData.cardList.size()) currentIndex = 0;
        isShowingAnswer = false;
        updateCardDisplay();
        if (isQuizMode) setupQuizOptions();
    }

    private void updateCardDisplay() {
        if (FlashcardData.cardList.isEmpty()) {
            tvCardText.setText("No cards yet. Tap Manage Cards to add one!");
            return;
        }
        Flashcard card = FlashcardData.cardList.get(currentIndex);
        tvCardText.setText(isShowingAnswer ? card.getAnswer() : card.getQuestion());
    }

    private void setupQuizOptions() {
        if (FlashcardData.cardList.isEmpty()) return;

        Flashcard currentCard = FlashcardData.cardList.get(currentIndex);
        String correctAnswer = currentCard.getAnswer();

        List<String> options = new ArrayList<>();
        options.add(correctAnswer);

        List<String> wrongAnswers = new ArrayList<>();
        for (Flashcard card : FlashcardData.cardList) {
            if (!card.getAnswer().equals(correctAnswer) && !wrongAnswers.contains(card.getAnswer())) {
                wrongAnswers.add(card.getAnswer());
            }
        }
        Collections.shuffle(wrongAnswers);

        for (String wrong : wrongAnswers) {
            if (options.size() >= 4) break;
            options.add(wrong);
        }

        int fillerNumber = 1;
        while (options.size() < 4) {
            options.add("Option " + fillerNumber);
            fillerNumber++;
        }

        Collections.shuffle(options);

        Button[] optionButtons = {btnOption1, btnOption2, btnOption3, btnOption4};
        for (int i = 0; i < 4; i++) {
            String optionText = options.get(i);
            optionButtons[i].setText(optionText);
            optionButtons[i].setBackgroundColor(Color.parseColor("#FFFFFF"));
            optionButtons[i].setEnabled(true);
            optionButtons[i].setOnClickListener(v -> checkAnswer(optionText, correctAnswer, optionButtons));
        }
    }

    private void checkAnswer(String selected, String correct, Button[] optionButtons) {
        for (Button btn : optionButtons) {
            btn.setEnabled(false);
            if (btn.getText().toString().equals(correct)) {
                btn.setBackgroundColor(Color.parseColor("#A5D6A7"));
            }
        }

        if (selected.equals(correct)) {
            Toast.makeText(this, "Correct! 🎉", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Wrong! Correct answer: " + correct, Toast.LENGTH_SHORT).show();
            for (Button btn : optionButtons) {
                if (btn.getText().toString().equals(selected)) {
                    btn.setBackgroundColor(Color.parseColor("#EF9A9A"));
                }
            }
        }
    }
}