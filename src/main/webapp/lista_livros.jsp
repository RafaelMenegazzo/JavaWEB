<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/water.css@2/out/water.css">
<title>Lista de livros</title>
</head>
<body>

	<c:choose>
 		<c:when test="${empty livros}">
 			<h1>NENHUM LIVRO CADASTRADO</h1>
 		</c:when>
 		<c:otherwise>
 		

<table border="1">
<tr>
 <th>Nome</th>
 <th>Autor</th>
 <th>genero</th>
 <th>ano</th>
 <th>editora</th>
 <th>Sinopse</th>
 </tr>
 
 
	 	<c:forEach var="l" items="${livros}">
			<tr>
			<td>${l.nome}</td>
			<td>${l.autor}</td>
			<td>${l.genero}</td>
			<td>${l.ano}</td>
			<td>${l.editora}</td>
			<td>${l.sinopse}</td>
			</tr>
		</c:forEach>
 
</table>

 		</c:otherwise>
</c:choose>


</body>
</html>