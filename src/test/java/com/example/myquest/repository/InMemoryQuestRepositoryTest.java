package com.example.myquest.repository;

import com.example.myquest.entities.Quest;
import com.example.myquest.entities.Question;
import org.junit.Assert;
import org.junit.Test;

public class InMemoryQuestRepositoryTest {

    @Test
    public void testQuestLoading() {
        Quest quest = InMemoryQuestRepository.getQuestById("quest1");
        Assert.assertNotNull("Квест не должен быть null", quest);
        Assert.assertEquals("Квест: Встреча с НЛО", quest.getTitle());
        Assert.assertNotNull("Начальный вопрос не должен быть null", quest.getStartQuestionId());

        Question startQuestion = quest.getQuestion(quest.getStartQuestionId());
        Assert.assertNotNull("Стартовый вопрос должен существовать", startQuestion);
        Assert.assertEquals("Ты потерял память. Принять вызов НЛО?", startQuestion.getText());
    }
}
