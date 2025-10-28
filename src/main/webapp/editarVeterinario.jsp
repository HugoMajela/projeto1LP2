<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="classes.Veterinario" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulário de Editar Veterinário</title>
</head>
<body>
	 <h2>Edição de Veterinário</h2>
    <form action="VeterinarioController" method="post">
        <%
        	Veterinario v = (Veterinario) request.getAttribute("veterinario");
            if (v == null){
            	v = new Veterinario();
            }
        %>

        <input type="text" name="id" value="<%= v.getId() %>" readonly><br><br>

        <label>Nome:</label><br>
        <input type="text" name="nome" value="<%= v.getNome() %>" required><br><br>

        <label>Idade:</label><br>
        <input type="number" name="idade" value="<%= v.getIdade() %>" required><br><br>

        <label>Telefone:</label><br>
        <input type="text" name="telefone" value="<%= v.getTelefone() %>" required><br><br>

        <input type="submit" value="Salvar">
        <a href="VeterinarioController">Cancelar</a>
    </form>
</body>
</html>