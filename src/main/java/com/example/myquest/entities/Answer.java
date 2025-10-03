package com.example.myquest.entities;

public class Answer {
    private String id;
    private String text;
    private String nextQuestionId;
    private boolean gameOver;
    private boolean win;

    public Answer(String id, String text, String nextQuestionId, boolean gameOver, boolean win) {
        this.id = id;
        this.text = text;
        this.nextQuestionId = nextQuestionId;
        this.gameOver = gameOver;
        this.win = win;
    }

    public String getId() {
        return id;
    }
    public String getText() {
        return text;
    }
    public String getNextQuestionId() {
        return nextQuestionId;
    }
    public boolean isGameOver() {
        return gameOver;
    }
    public boolean isWin() {
        return win;
    }
}
