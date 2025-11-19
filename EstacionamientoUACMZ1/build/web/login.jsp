<%-- 
    Document   : login
    Created on : Nov 14, 2025, 2:45:03 PM
    Author     : velia
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Iniciar Sesión</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>

<body class="body-login">
<div class="contenedor-glass">
    <h2 class="texto-blanco text-center">Iniciar Sesión</h2>
<% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>
    <form action="LoginServlet" method="POST" class="mt-3">
        <label class="texto-blanco">Correo:</label>
        <input type="text" name="correo" class="form-control mb-3" required>

        <label class="texto-blanco">Contraseña:</label>
        <input type="password" name="contrasena" class="form-control mb-3" required>

        <button type="submit" class="btn btn-guinda w-100 mt-3">Entrar</button>
    </form>

    <div class="text-center mt-3">
        <a href="index.jsp" class="texto-blanco">Regresar</a>
    </div>
</div>

</body>
</html>
