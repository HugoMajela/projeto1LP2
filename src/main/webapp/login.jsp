<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login - Clínica Veterinária</title>
</head>
<body>
	<h2>Login</h2>
    <form action="Login" method="post">
        <label>Usuário:</label><input type="text" name="usuario" required><br><br>
		<label>Senha:</label><input type="password" name="senha" required><br><br>
		<input type="submit" value="Entrar">
    </form>
</body>
</html>