<%-- src/main/webapp/login.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>
    <div style="width: 400px; margin: 50px auto;">
        <h2>Connexion (via JSP)</h2>
        
        <%-- Affichage des messages d'erreur si présents dans la requête --%>
        <c:if test="${not empty erreurMessage}">
            <p style="color: red;">${erreurMessage}</p>
        </c:if>
        
        <%-- Le formulaire soumet les données au contrôleur (Servlet) --%>
        <form action="LoginServlet" method="post">
            <p>
                <label for="email">Email :</label>
                <input type="email" id="email" name="email" required="required" />
            </p>
            <p>
                <label for="motDePasse">Mot de passe :</label>
                <input type="password" id="motDePasse" name="motDePasse" required="required" />
            </p>
            <input type="submit" value="Se Connecter" />
        </form>
    </div>
</body>
</html>