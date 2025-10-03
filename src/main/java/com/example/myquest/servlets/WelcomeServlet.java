package com.example.myquest.servlets;

import com.example.myquest.entities.GameState;
import com.example.myquest.entities.Quest;
import com.example.myquest.services.QuestService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private QuestService questService = new QuestService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/welcome.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String playerName = request.getParameter("playerName");

        HttpSession session = request.getSession();

        Quest quest = questService.getQuest("quest1");
        if (quest == null) {
            response.getWriter().println("Квест не найден!");
            return;
        }

        GameState gameState = new GameState(quest.getId(), quest.getStartQuestionId());
        gameState.setPlayerName(playerName);

        session.setAttribute("gameState", gameState);

        Integer gameCount = (Integer) session.getAttribute("gameCount");
        if (gameCount == null) {
            gameCount = 0;
        }
        gameCount++;
        session.setAttribute("gameCount", gameCount);

        response.sendRedirect(request.getContextPath() + "/quest");
    }
}
