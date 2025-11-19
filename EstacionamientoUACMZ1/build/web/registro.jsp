<%-- 
    Document   : registro
    Created on : Nov 14, 2025, 2:45:24 PM
    Author     : velia
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Crear Cuenta</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>

<body class="body-registro">

<div class="contenedor-glass">
    <h2 class="texto-blanco text-center">Crear Cuenta</h2>

    <form action="UsuarioServlet" method="POST" class="mt-3">

        <label class="texto-blanco">Nombre:</label>
        <input type="text" name="nombre" class="form-control mb-3" required>

        <label class="texto-blanco">Tipo de Usuario:</label>
        <select name="tipo" class="form-control mb-3" required>
            <option value="Alumno">Alumno</option>
            <option value="Maestro">Maestro</option>
            <option value="Visitante">Visitante</option>
        </select>

        <label class="texto-blanco">Correo:</label>
        <input type="email" name="correo" class="form-control mb-3" required>

        <label class="texto-blanco">Contraseña:</label>
        <input type="password" name="contrasena" class="form-control mb-3" required>

        <button class="btn btn-guinda w-100 mt-2" type="submit">Registrar</button>
    </form>

    <div class="text-center mt-3">
        <a href="index.jsp" class="texto-blanco">Regresar</a>
    </div>
</div>

</body>
</html>
