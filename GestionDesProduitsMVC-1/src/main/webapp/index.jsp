<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Produits</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        table { border-collapse: collapse; width: 80%; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .btn { padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .modifier { background-color: #4CAF50; color: white; }
        .supprimer { background-color: #f44336; color: white; }
        .logout { background-color: #555; color: white; padding: 10px; text-decoration: none; }
        .admin-only { background-color: #f9f9f9; padding: 15px; border: 1px solid #ddd; margin: 10px 0; }
        .user-only { color: #888; font-style: italic; }
    </style>
</head>
<body>

<h2>Gestion des Produits (MVC1)</h2>
<p>Connecté en tant que : <strong>${sessionScope.user}</strong> (rôle : ${sessionScope.role})</p>
<a href="logout" class="logout">Déconnexion</a>
<hr/>

<!-- SECTION ADMIN UNIQUEMENT (Ajouter/Modifier) -->
<c:if test="${sessionScope.role == 'ADMIN'}">
    <div class="admin-only">
        <h3>${produitEdit != null ? 'Modifier un produit' : 'Ajouter un produit'}</h3>
        <form action="${produitEdit != null ? 'updateProduit' : 'addProduit'}" method="post">
            <c:if test="${produitEdit != null}">
                <input type="hidden" name="idProduit" value="${produitEdit.idProduit}"/>
            </c:if>
            Nom : <input type="text" name="nom" value="${produitEdit.nom}" required/><br/><br/>
            Description : <input type="text" name="description" value="${produitEdit.description}" required/><br/><br/>
            Prix : <input type="text" name="prix" value="${produitEdit.prix}" required/><br/><br/>
            <input type="submit" value="${produitEdit != null ? 'Modifier' : 'Ajouter'}"/>
        </form>
    </div>
</c:if>

<hr/>

<!-- RECHERCHE (accessible à tout le monde) -->
<h3>Rechercher un produit par ID</h3>
<form action="listProduits" method="get">
    ID : <input type="text" name="idProduit"/>
    <input type="submit" value="Rechercher"/>
</form>

<hr/>

<!-- TABLEAU DES PRODUITS -->
<h3>Liste des produits</h3>
<table border="1">
    <thead>
        <tr><th>ID</th><th>Nom</th><th>Description</th><th>Prix</th></tr>
    </thead>
    <tbody>
        <c:forEach items="${listeProduits}" var="p">
            <tr>
                <td>${p.idProduit}</td>
                <td>${p.nom}</td>
                <td>${p.description}</td>
                <td>${p.prix}</td>
                <td>
                    <c:if test="${sessionScope.role == 'ADMIN'}">
                        <a href="editProduit?id=${p.idProduit}" class="btn modifier">Modifier</a>
                        <a href="deleteProduit?id=${p.idProduit}" class="btn supprimer" onclick="return confirm('Supprimer ce produit ?')">Supprimer</a>
                    </c:if>
                    <!-- USER : rien du tout, cellule vide -->
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>