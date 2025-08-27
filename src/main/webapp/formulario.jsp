<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/water.css@2/out/water.css">
<meta charset="UTF-8">
<title>Cadastro de livros</title>
</head>
<body>

	<fieldset>
		<h1>Cadastro de livros</h1>
		<form action="LivroServlet"method="post">
			<label>Nome:</label>
			<input  type="text" name="nome" placeholder="Digite o nome do livro">
			<br>
			<label>Gênero: </label>
			<input type="text" name="genero" placeholder="Digite o genero do livro">
			<br>
			<label>Autor: </label>
			<input type="text" name="autor" placeholder="Digite o autor do livro">
			<br>
			<label>Ano de Lançamento: </label>
			<input type="text" name="ano" placeholder="Digite o ano de lançamento">
			<br>
			<label>Editora: </label>
			<input type="text" name="editora" placeholder="Digite a editora">
			<br>
			<label>Resumo/sinopse do livro</label>
			<br>
			<textarea cols=40 rows="5" placeholder="Escreva aqui" name="sinopse"></textarea>
			<br>
			<input type="submit" name="enviar">
			
	
		</form>
	</fieldset>

</body>
</html>