package com.example.myquest.entities;

public class GameState {
    private String questId;
    private String currentQuestionId;
    private boolean gameOver;
    private boolean win;


    private String playerName;

    public GameState(String questId, String startQuestionId) {
        this.questId = questId;
        this.currentQuestionId = startQuestionId;
        this.gameOver = false;
        this.win = false;
    }


    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }


    public String getQuestId() {
        return questId;
    }
    public String getCurrentQuestionId() {
        return currentQuestionId;
    }
    public void setCurrentQuestionId(String currentQuestionId) {
        this.currentQuestionId = currentQuestionId;
    }
    public boolean isGameOver() {
        return gameOver;
    }
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    public boolean isWin() {
        return win;
    }
    public void setWin(boolean win) {
        this.win = win;
    }
    public void reset(String startQuestionId) {
        this.currentQuestionId = startQuestionId;
        this.gameOver = false;
        this.win = false;
    }
}
