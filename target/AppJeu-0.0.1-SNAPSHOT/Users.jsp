<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.model.User" %>
<%@ page import="jakarta.servlet.ServletContext" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return; // Arrêter l'exécution du reste de la page
    }
%>

<html>
<head>
    <title>Users</title>
    <link  rel="stylesheet" href="<%=request.getContextPath()%>">
    <style>
        body {
            color: #555;
            background-color: #5B9EED;
            font-family: sans-serif;
        }
        .list-wrapper {
            max-width: 400px;
            margin: 50px auto;
        }
        .list {
            background: #fff;
            border-radius: 2px;
            list-style: none;
            padding: 10px 20px;
        }
        .list-item {
            display: flex;
            margin: 10px;
            padding-bottom: 5px;
            padding-top: 5px;
            border-bottom: 1px solid rgba(0, 0, 0, 0.1);
        }
        .list-item:last-child {
            border-bottom: none;
        }
        .list-item-content {
            margin-left: 20px;
        }
        .list-item-content h4, .list-item-content p {
            margin: 0;
        }
        .list-item-content h4 {
            margin-top: 10px;
            font-size: 18px;
        }
        .list-item-content p {
            margin-top: 5px;
            color: #aaa;
        }
    </style>
    <style>
        #myButton {
            width: 120px;
            height: 40px;
            background-color: #000000;
            border-radius: 10px;
            padding: 10px 20px;
            margin: auto;
            font-size: 16px;
            font-family: "Inter", sans-serif;
            font-weight: bold;
            color: #FFFFFF;
            text-align: center;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        #myButton:hover {
            background-color: #FFFFFF;
            color: #000000;
        }
    </style>
</head>
<body>
<button id="myButton">Go back</button>




<%
    ServletContext context = request.getServletContext();
    Object usersObj = context.getAttribute("users");

    if (usersObj == null) {
        out.println("<p>Aucun utilisateur trouvé.</p>");
    } else if (usersObj instanceof List) {
        List<User> users = (List<User>) usersObj;

        if (users.isEmpty()) {
            out.println("<p>Aucun utilisateur enregistré.</p>");
        } else {
            out.println("<ul class='list'>");
            for (User user1 : users) {
                out.println("<li class='list-item'><div class='list-item-content'><h4>" + user1.getEmail() + "</h4><p>Nom: " +user1.getNom()+ "</p></div></li>");
            }
            out.println("</ul>");
        }
    } else {
        out.println("<p>Erreur: L'attribut 'users' n'est pas du type attendu.</p>");
    }
%>
</body>
<script>
    document.getElementById("myButton").addEventListener("click", function() {
        window.history.back();
    });
</script>
</html>
