<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Página Principal</title>
</head>
<body>
	<h2>Bem-vindo ao Sistema da Clínica</h2>
    <p>Usuário logado: <%= request.getAttribute("usuario") %></p>
    <a href="VeterinarioController">Gerenciar Veterinários</a>
</body>
</html>