<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, com.model.User" %>

<%
    // Vérifier si l'utilisateur est connecté
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return; // Arrêter l'exécution du reste de la page
    }

    // Récupérer la liste des utilisateurs depuis le contexte de l'application
    List<User> users = (List<User>) application.getAttribute("users");
    User currentUser = (User) session.getAttribute("user");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Scores</title>
    <link rel="stylesheet" href="style/scorestyle.css">
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath() %>/style/scorestyle.css">
</head>
<body>

<h2>Meilleurs Scores</h2>

<% if (currentUser != null) { %>
<h3>Ton Meilleur Score : <%= currentUser.getBestScore() %></h3>
<% } else { %>
<h3>Impossible de récupérer votre score.</h3>
<% } %>

<h3>Top Scores :</h3>

<% if (users != null && !users.isEmpty()) { %>
<ul>
    <% for (User u : users) { %>
    <li><%= u.getNom() %> : <%= u.getBestScore() %> points</li>
    <% } %>
</ul>
<% } else { %>
<p>Aucun score disponible.</p>
<% } %>

<a href="Home.jsp">Retour au jeu</a> |
<a href="LogoutServlet">Se déconnecter</a>

</body>
</html>
