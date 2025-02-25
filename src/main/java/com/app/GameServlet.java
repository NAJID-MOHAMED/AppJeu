package com.app;

import com.model.Game;
import com.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/GameServlet")
public class GameServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Game game = (Game) session.getAttribute("game");
        User user = (User) session.getAttribute("user");

        if (game == null) {
            game = new Game();
            session.setAttribute("game", game);
        }

        int roll = game.rollDice();
        if (roll == -1) {
            user.setBestScore(game.getScore());
        }

        response.sendRedirect("Home.jsp");
    }
}
