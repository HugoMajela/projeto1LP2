<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulário de Veterinário</title>
</head>
<body>
	 <h2>Cadastro de Veterinário</h2>
    <form action="VeterinarioController" method="post">

        <input type="text" name="id" value="0" readonly><br><br>

        <label>Nome:</label><br>
        <input type="text" name="nome" required><br><br>

        <label>Idade:</label><br>
        <input type="number" name="idade" required><br><br>

        <label>Telefone:</label><br>
        <input type="text" name="telefone" required><br><br>

        <label>Usuário:</label><br>
        <input type="text" name="usuario" required><br><br>

        <label>Senha:</label><br>
        <input type="password" name="senha" required><br><br>

        <input type="submit" value="Salvar">
        <a href="VeterinarioController">Cancelar</a>
    </form>
</body>
</html>