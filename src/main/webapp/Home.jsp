<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.model.User, com.model.Game" %>

<%
    // Vérifier si l'utilisateur est connecté
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return; // Arrêter l'exécution
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Accueil</title>
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath() %>/style/Homestyle.css">
    <script src="https://unpkg.com/feather-icons"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>

<div class="header">
    <div class="header__logo">
        <span>MyApp</span>
    </div>
    <nav class="navbar">
        <ul class="navbar__menu">
            <li class="navbar__item">
                <a href="#" class="navbar__link"><i data-feather="home"></i><span>Home</span></a>
            </li>
            <li class="navbar__item">
                <a href="messages.jsp" class="navbar__link"><i data-feather="message-square"></i><span>Messages</span></a>
            </li>
            <li class="navbar__item">
                <a href="Users.jsp" class="navbar__link"><i data-feather="users"></i><span>Users</span></a>
            </li>
            <li class="navbar__item">
                <a href="projects.jsp" class="navbar__link"><i data-feather="folder"></i><span>Projects</span></a>
            </li>
            <li class="navbar__item">
                <a href="Score.jsp" class="navbar__link"><i class="fa-solid fa-star"></i><span>Best Score</span></a>
            </li>
            <li class="navbar__item">
                <a href="help.jsp" class="navbar__link"><i data-feather="help-circle"></i><span>Help</span></a>
            </li>
            <li class="navbar__item">
                <a href="${pageContext.request.contextPath}" class="navbar__link"><i data-feather="settings"></i><span>Deconnexion</span></a>
            </li>
        </ul>
    </nav>
</div>

<h2>Meilleurs Scores</h2>

<%
    List<User> users = (List<User>) application.getAttribute("users");
    if (users != null) {
%>
<h3>Top Scores :</h3>
<ul>
    <% for (User userItem : users) { %>
    <li><%= userItem.getNom() %> : <%= userItem.getBestScore() %> points</li>
    <% } %>
</ul>
<% } else { %>
<p>Aucun score disponible.</p>
<% } %>

<h2>Bienvenue, <%= user.getNom() %> !</h2>

<<%@ page import="com.model.Game" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    Game game = (Game) session.getAttribute("game");
    if (game == null) {
        game = new Game();
        session.setAttribute("game", game);
    }
%>

<p>Nombre de lancés restants: ${game.rollsLeft}</p>
<p>Score actuel: ${game.score}</p>

<c:choose>
    <c:when test="${game.rollsLeft > 0}">
        <div class="container">
            <form action="GameServlet" method="GET">
                <button type="submit" class="button-36">Play</button>
            </form>
        </div>
    </c:when>
    <c:otherwise>
        <p>Partie terminée ! Ton score final est ${game.score}.</p>
        <div class="container">
            <form action="Home.jsp" method="GET">
                <button type="submit" class="button-36">Replay</button>
            </form>
        </div>
        ${game.rollsLeft <0}
    </c:otherwise>
</c:choose>


<br>
<a href="scores.jsp">Voir les meilleurs scores</a>

<script>
    window.onload = function() {
        feather.replace(); // Ensures icons load properly
    };
</script>

</body>
</html>
