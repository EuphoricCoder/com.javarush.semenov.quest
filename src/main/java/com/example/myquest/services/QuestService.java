package com.example.myquest.services;

import com.example.myquest.entities.Answer;
import com.example.myquest.entities.GameState;
import com.example.myquest.entities.Question;
import com.example.myquest.entities.Quest;
import com.example.myquest.repository.InMemoryQuestRepository;

public class QuestService {

    public Quest getQuest(String questId) {
        return InMemoryQuestRepository.getQuestById(questId);
    }


    public void processAnswer(GameState gameState, Quest quest, String answerId) {
        Question currentQuestion = quest.getQuestion(gameState.getCurrentQuestionId());
        if (currentQuestion == null) {
            gameState.setGameOver(true);
            return;
        }

        Answer chosenAnswer = null;
        for (Answer answer : currentQuestion.getAnswers()) {
            if (answer.getId().equals(answerId)) {
                chosenAnswer = answer;
                break;
            }
        }
        if (chosenAnswer != null) {
            if (chosenAnswer.isGameOver()) {
                gameState.setGameOver(true);
                gameState.setWin(chosenAnswer.isWin());
            } else {
                gameState.setCurrentQuestionId(chosenAnswer.getNextQuestionId());
            }
        }
    }
}
