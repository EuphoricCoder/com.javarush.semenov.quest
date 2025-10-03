package com.example.myquest.services;

import com.example.myquest.entities.Answer;
import com.example.myquest.entities.GameState;
import com.example.myquest.entities.Question;
import com.example.myquest.entities.Quest;
import com.example.myquest.repository.InMemoryQuestRepository;
import org.junit.Assert;
import org.junit.Test;

public class QuestFlowTest {

    @Test
    public void testWinningPath() {
        Quest quest = InMemoryQuestRepository.getQuestById("quest1");
        GameState state = new GameState(quest.getId(), quest.getStartQuestionId());

        Question q1 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer1 = q1.getAnswers().stream()
                .filter(a -> a.getId().equals("q1_a1"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull("Ответ 'Принять' должен быть найден", answer1);
        Assert.assertFalse("После первого ответа игра не должна завершаться", answer1.isGameOver());
        state.setCurrentQuestionId(answer1.getNextQuestionId());
        Assert.assertEquals("Должны перейти к вопросу q2", "q2", state.getCurrentQuestionId());

        Question q2 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer2 = q2.getAnswers().stream()
                .filter(a -> a.getId().equals("q2_a1"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull("Ответ 'Подняться' должен быть найден", answer2);
        Assert.assertFalse("После второго ответа игра не должна завершаться", answer2.isGameOver());
        state.setCurrentQuestionId(answer2.getNextQuestionId());
        Assert.assertEquals("Должны перейти к вопросу q3", "q3", state.getCurrentQuestionId());

        Question q3 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer3 = q3.getAnswers().stream()
                .filter(a -> a.getId().equals("q3_a1"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull("Ответ 'Рассказать правду' должен быть найден", answer3);
        Assert.assertTrue("После ответа 'Рассказать правду' игра должна завершаться", answer3.isGameOver());
        Assert.assertTrue("Ответ 'Рассказать правду' должен привести к победе", answer3.isWin());
    }

    @Test
    public void testLosingPathOnFirstQuestion() {
        Quest quest = InMemoryQuestRepository.getQuestById("quest1");
        GameState state = new GameState(quest.getId(), quest.getStartQuestionId());

        Question q1 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer = q1.getAnswers().stream()
                .filter(a -> a.getId().equals("q1_a2"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull("Ответ 'Отклонить' должен быть найден", answer);
        Assert.assertTrue("При выборе 'Отклонить' игра должна завершаться", answer.isGameOver());
        Assert.assertFalse("Ответ 'Отклонить' должен приводить к поражению", answer.isWin());
    }

    @Test
    public void testLosingPathOnSecondQuestion() {
        Quest quest = InMemoryQuestRepository.getQuestById("quest1");
        GameState state = new GameState(quest.getId(), quest.getStartQuestionId());

        Question q1 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer1 = q1.getAnswers().stream()
                .filter(a -> a.getId().equals("q1_a1"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull(answer1);
        state.setCurrentQuestionId(answer1.getNextQuestionId());
        Assert.assertEquals("Должны перейти к вопросу q2", "q2", state.getCurrentQuestionId());

        Question q2 = quest.getQuestion(state.getCurrentQuestionId());
        Answer answer2 = q2.getAnswers().stream()
                .filter(a -> a.getId().equals("q2_a2"))
                .findFirst()
                .orElse(null);
        Assert.assertNotNull("Ответ 'Отказаться' должен быть найден", answer2);
        Assert.assertTrue("При выборе 'Отказаться' игра должна завершаться", answer2.isGameOver());
        Assert.assertFalse("Ответ 'Отказаться' должен приводить к поражению", answer2.isWin());
    }
}
