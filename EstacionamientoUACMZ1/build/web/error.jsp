<%-- 
    Document   : error
    Created on : Nov 14, 2025, 2:46:40 PM
    Author     : velia
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>

<body class="body-generico">

<div class="contenedor-glass">
    <h2 class="texto-blanco text-center">Ha ocurrido un error</h2>
    <p class="texto-blanco text-center">
        <%= request.getAttribute("mensajeError") != null ? request.getAttribute("mensajeError") : "Error desconocido" %>
    </p>

    <a href="index.jsp" class="btn btn-guinda w-100 mt-3">Volver al inicio</a>
</div>

</body>
</html>
