package com.example.myquest.servlets;

import com.example.myquest.entities.GameState;
import com.example.myquest.entities.Question;
import com.example.myquest.entities.Answer;
import com.example.myquest.entities.Quest;
import com.example.myquest.services.QuestService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/quest")
public class QuestServlet extends HttpServlet {
    private static final String GAME_STATE_SESSION = "gameState";
    private static final String GAME_COUNT_SESSION = "gameCount";

    private QuestService questService = new QuestService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        GameState gameState = (GameState) session.getAttribute(GAME_STATE_SESSION);

        Quest quest = questService.getQuest("quest1");

        if (gameState == null || "true".equals(req.getParameter("restart"))) {
            gameState = new GameState(quest.getId(), quest.getStartQuestionId());
            session.setAttribute(GAME_STATE_SESSION, gameState);

            Integer gameCount = (Integer) session.getAttribute(GAME_COUNT_SESSION);
            if (gameCount == null) {
                gameCount = 0;
            }
            gameCount++;
            session.setAttribute(GAME_COUNT_SESSION, gameCount);
        }

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>" + quest.getTitle() + "</title></head><body>");
        out.println("<h1>" + quest.getTitle() + "</h1>");

        Integer gameCount = (Integer) session.getAttribute(GAME_COUNT_SESSION);
        if (gameCount == null) gameCount = 0;
        out.println("<p>Игры в этой сессии: <strong>" + gameCount + "</strong></p>");

        if (gameState.isGameOver()) {
            if (gameState.isWin()) {
                out.println("<p><b>Поздравляем, вы выиграли!</b></p>");
            } else {
                out.println("<p><b>Увы, вы проиграли.</b></p>");
            }
            out.println("<a href='quest?restart=true'>Начать заново</a>");
        } else {
            Question currentQuestion = quest.getQuestion(gameState.getCurrentQuestionId());
            out.println("<p>" + currentQuestion.getText() + "</p>");

            out.println("<form method='post'>");
            List<Answer> answers = currentQuestion.getAnswers();
            for (Answer ans : answers) {
                out.println("<input type='radio' name='answerId' value='" + ans.getId() + "'> "
                        + ans.getText() + "<br>");
            }
            out.println("<input type='submit' value='Ответить'>");
            out.println("</form>");
        }
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        GameState gameState = (GameState) session.getAttribute(GAME_STATE_SESSION);
        if (gameState == null) {
            resp.sendRedirect("quest");
            return;
        }

        String answerId = req.getParameter("answerId");
        if (answerId != null) {
            Quest quest = questService.getQuest(gameState.getQuestId());
            questService.processAnswer(gameState, quest, answerId);
        }

        resp.sendRedirect("quest");
    }
}
