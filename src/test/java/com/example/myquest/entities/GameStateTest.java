package com.example.myquest.entities;

import org.junit.Assert;
import org.junit.Test;

public class GameStateTest {

    @Test
    public void testGameStateInitialization() {
        GameState state = new GameState("quest1", "q1");
        Assert.assertEquals("quest1", state.getQuestId());
        Assert.assertEquals("q1", state.getCurrentQuestionId());
        Assert.assertFalse("Новая игра не должна быть завершена", state.isGameOver());
        Assert.assertFalse("Новая игра не должна быть выиграна", state.isWin());
    }

    @Test
    public void testGameStateReset() {
        GameState state = new GameState("quest1", "q1");
        state.setCurrentQuestionId("q3");
        state.setGameOver(true);
        state.setWin(true);

        state.reset("q1");

        Assert.assertEquals("После сброса текущий вопрос должен стать стартовым", "q1", state.getCurrentQuestionId());
        Assert.assertFalse("После сброса игра не должна быть завершена", state.isGameOver());
        Assert.assertFalse("После сброса флаг победы должен быть сброшен", state.isWin());
    }
}
