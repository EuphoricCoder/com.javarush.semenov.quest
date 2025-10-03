package com.example.myquest.entities;

import java.util.Map;

public class Quest {
    private String id;
    private String title;
    private String startQuestionId;
    private Map<String, Question> questions;

    public Quest(String id, String title, String startQuestionId, Map<String, Question> questions) {
        this.id = id;
        this.title = title;
        this.startQuestionId = startQuestionId;
        this.questions = questions;
    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getStartQuestionId() {
        return startQuestionId;
    }
    public Question getQuestion(String questionId) {
        return questions.get(questionId);
    }
}
