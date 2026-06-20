package com.example.flashcardquizapp;

import java.util.ArrayList;
import java.util.List;

public class FlashcardData {
    public static List<Flashcard> cardList = new ArrayList<>();

    static {
        cardList.add(new Flashcard("What is the capital of France?", "Paris"));
        cardList.add(new Flashcard("What is 5 + 7?", "12"));
        cardList.add(new Flashcard("Who wrote Romeo and Juliet?", "William Shakespeare"));
    }
}