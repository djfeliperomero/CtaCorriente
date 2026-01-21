<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Banco Platinum - Login</title>
</head>
<body>
    <h2>Ingreso Ejecutivos</h2>
    <form action="LoginServlet" method="post">
        Usuario: <input type="text" name="txtUsuario"><br>
        Password: <input type="password" name="txtPass"><br>
        <input type="submit" value="Entrar">
    </form>
</body>
</html>