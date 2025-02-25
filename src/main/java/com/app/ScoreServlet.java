package com.app;

import java.io.IOException;
import java.util.List;

import com.model.User;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class ScoreServlet1
 */
@WebServlet("/ScoreServlet")
public class ScoreServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext context=(ServletContext) getServletConfig();
        List<User> users = (List<User>) context.getAttribute("users");
        response.setContentType("text/html");
        
        response.getWriter().println("<h2>Meilleurs Scores :</h2>");
        for (User user : users) {
            response.getWriter().println(user.getNom() + " - " + user.getBestScore() + "<br>");
        }
    }

	
	
	/*protected void play(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// On récupére la session de l'User en cours
		HttpSession session = request.getSession();

		// On récupére de la session, les informations du joueur en cours
		User user = (User) session.getAttribute("user");

		// Pour gérer les données de l'application dans le ServletContext
		IGameDataManagement gameContext = (IGameDataManagement) getServletContext().getAttribute("gameData");

		// Cette objet déjà inséré dans la session au moment de login
		GameState gameSate = (GameState) session.getAttribute("gameState");

		// On teste si le nombre de lancers autorisés par le jeu n'est pas
		// atteint. Si oui "Game over"
		if (user.getCompteurLancer() == 20) {

			if (!gameSate.isGameOver()) {
				// On ajoute un message d'information
				gameSate.addMessage(new Message("Game Over", Message.INFO));

				// On vérifie s'il faut mettre à jour le meilleur score pour ce joueur
				if (user.getScore() > user.getBestScore()) {

					// Si oui alors mise à jour des données dans la session
					user.setBestScore(user.getScore());

					// Mise à jour des données dans le contexte de l'application
					gameContext.updateScore(user);
				}

			}

			// On indique que le jeu est terminé
			gameSate.setGameOver(true);

			// On redirige vers la vue par une redirection au niveau du serveur
			getServletContext().getRequestDispatcher("/WEB-INF/vues/back/userHome.jsp").forward(request, response);

			// On arrete l'execution
			return;

		} else { // on peut omettre else ici car on a fait un retrun à la fin de
					// if

			// Lancer un dé (générer un nombre aléatoire dans l'intervalle 1,6)
			int resultat = new Random().nextInt(1, 7);

			// On ajoute un message indiquant le résultat du lancé
			gameSate.addMessage(new Message(String.valueOf(resultat), Message.INFO));

			// On compare le résultat en cours avec l'ancien résultat.
			// si ce n'est pas le premier lancer, ce dernier existe dans la session

			if (session.getAttribute("old_result") != null) {

				// si les deux résultats sont les memes on incrémente le score
				// avec 20 points
				if (((Integer) session.getAttribute("old_result")).intValue() == resultat) {

					// Augmenter le score de 20 points
					user.setScore(user.getScore() + 20);

					// On ajoute une indication du succès dans un message
					// d'information
					gameSate.addMessage(new Message(" Gagné !", Message.INFO));

				}

			}

			// on stocke le résultat obtenu dans le dernier lancer
			session.setAttribute("old_result", resultat);

			// on incrémente le nombre de lancer
			user.incrementLance();
			// on redirige vers la vue qui va afficher les message associés au
			// dernier
			// lancé
			getServletContext().getRequestDispatcher("/WEB-INF/vues/back/userHome.jsp").forward(request, response);

			// Fin
			return;

		}
		*/
	

}
