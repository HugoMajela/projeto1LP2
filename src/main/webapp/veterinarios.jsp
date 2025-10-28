<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, classes.Veterinario" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gerenciar Veterinários</title>
</head>
<body>
	<h2>Lista de Veterinários</h2>
    <a href="formVeterinario.jsp">Cadastrar Novo</a><br><br>

    <table>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Idade</th>
            <th>Telefone</th>
            <th>Ações</th>
        </tr>
        <%
            ArrayList<Veterinario> lista = (ArrayList<Veterinario>) request.getAttribute("veterinarios");
            if (lista != null) {
                for (Veterinario v : lista) {
        %>
        <tr>
            <td><%= v.getId() %></td>
            <td><%= v.getNome() %></td>
            <td><%= v.getIdade() %></td>
            <td><%= v.getTelefone() %></td>
            <td>
                <a href="VeterinarioController?acao=editar&id=<%=v.getId()%>">Editar</a> |
                <a href="VeterinarioController?acao=excluir&id=<%=v.getId()%>">Excluir</a> |
                <a href="detalheVeterinario.jsp?id=<%=v.getId()%>">Detalhes</a>
            </td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="5">Nenhum veterinário encontrado.</td></tr>
        <% } %>
    </table>
</body>
</html>