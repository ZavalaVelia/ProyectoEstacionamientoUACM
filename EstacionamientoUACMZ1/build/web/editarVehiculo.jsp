<%-- 
    Document   : editarVehiculo
    Created on : Nov 17, 2025, 11:57:53 AM
    Author     : velia
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Vehiculo" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Vehículo</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body class="body-vehiculos">

<jsp:include page="navbar.jsp"/>

<div class="contenedor-glass">
    <h3 class="texto-blanco text-center">Editar Vehículo</h3>

    <%
        Vehiculo v = (Vehiculo) request.getAttribute("vehiculo");
        if (v == null) {
    %>
        <div class="alert alert-danger">Vehículo no encontrado.</div>
    <%
        } else {
    %>

    <form action="editarVehiculo" method="post" class="mt-3">
        <input type="hidden" name="id_vehiculo" value="<%= v.getId_vehiculo() %>">

        <label class="texto-blanco">Placa</label>
        <input type="text" name="placa" class="form-control mb-2" value="<%= v.getPlaca() %>" required>

        <label class="texto-blanco">Marca</label>
        <input type="text" name="marca" class="form-control mb-2" value="<%= v.getMarca() %>" required>

        <label class="texto-blanco">Color</label>
        <input type="text" name="color" class="form-control mb-2" value="<%= v.getColor() %>" required>

        <label class="texto-blanco">Tipo</label>
        <select name="tipov" class="form-control mb-3">
            <option value="Vehiculo" <%= "Automovil".equals(v.getTipov()) ? "selected" : "" %>>Automovil</option>
            <option value="Motocicleta" <%= "Motocicleta".equals(v.getTipov()) ? "selected" : "" %>>Motocicleta</option>
            
        </select>

        <button type="submit" class="btn btn-guinda w-100">Guardar cambios</button>
    </form>

    <a href="vehiculo" class="btn btn-light w-100 mt-3">Volver</a>

    <%
        }
    %>
</div>

</body>
</html>
