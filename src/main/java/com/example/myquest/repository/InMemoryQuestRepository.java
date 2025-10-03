package com.example.myquest.repository;

import com.example.myquest.entities.Answer;
import com.example.myquest.entities.Question;
import com.example.myquest.entities.Quest;

import java.util.*;

public class InMemoryQuestRepository {
    private static Map<String, Quest> questMap = new HashMap<>();

    static {
        // Вопрос 1
        Answer q1_a1 = new Answer("q1_a1", "Принять", "q2", false, false);
        Answer q1_a2 = new Answer("q1_a2", "Отклонить", null, true, false);
        Question q1 = new Question("q1", "Ты потерял память. Принять вызов НЛО?", Arrays.asList(q1_a1, q1_a2));

        // Вопрос 2
        Answer q2_a1 = new Answer("q2_a1", "Подняться", "q3", false, false);
        Answer q2_a2 = new Answer("q2_a2", "Отказаться", null, true, false);
        Question q2 = new Question("q2", "Ты принял вызов. Подняться на мостик к капитану?", Arrays.asList(q2_a1, q2_a2));

        // Вопрос 3
        Answer q3_a1 = new Answer("q3_a1", "Рассказать правду", null, true, true);
        Answer q3_a2 = new Answer("q3_a2", "Соврать", null, true, false);
        Question q3 = new Question("q3", "Вы поднялись на мостик. Капитан спрашивает, кто вы. Рассказать правду или соврать?", Arrays.asList(q3_a1, q3_a2));

        Map<String, Question> questions = new HashMap<>();
        questions.put(q1.getId(), q1);
        questions.put(q2.getId(), q2);
        questions.put(q3.getId(), q3);

        Quest quest = new Quest("quest1", "Квест: Встреча с НЛО", q1.getId(), questions);
        questMap.put(quest.getId(), quest);
    }

    public static Quest getQuestById(String questId) {
        return questMap.get(questId);
    }
}
