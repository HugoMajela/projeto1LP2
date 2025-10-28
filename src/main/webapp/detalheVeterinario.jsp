<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="classes.VeterinarioDAO, classes.Veterinario" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalhes do Veterinário</title>
</head>
<body>
	 <%
	   	int id = Integer.parseInt(request.getParameter("id"));
        VeterinarioDAO dao = new VeterinarioDAO();
        Veterinario v = dao.selecionarPorId(id);
    %>

    <h2>Detalhes do Veterinário</h2>
    <p><b>ID:</b> <%= v.getId() %></p>
    <p><b>Nome:</b> <%= v.getNome() %></p>
    <p><b>Idade:</b> <%= v.getIdade() %></p>
    <p><b>Telefone:</b> <%= v.getTelefone() %></p>
    <p><b>Usuário:</b> <%= v.getUsuario() %></p>
    <p><b>Senha:</b> <%= v.getSenha() %></p>

    <a href="VeterinarioController">Voltar</a>
</body>
</html>