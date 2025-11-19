<%-- 
    Document   : vehiculos
    Created on : Nov 14, 2025, 2:45:51 PM
    Author     : velia
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Vehículos</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>

<body class="body-vehiculos">

<jsp:include page="navbar.jsp"></jsp:include>

<div class="contenedor-glass">

    <h2 class="texto-blanco text-center">Mis Vehículos</h2>

    <!-- ========== FORMULARIO DE REGISTRO ========== -->
    <form action="vehiculo" method="post" class="card p-3 mt-3 bg-dark text-white">

        <h4 class="text-center mb-3">Registrar Vehículo</h4>

        <div class="row">
            <div class="col-md-6 mb-3">
                <label>Placa</label>
                <input type="text" name="placa" class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Marca</label>
                <input type="text" name="marca" class="form-control" required>
            </div>
        </div>

        <div class="row">

            <div class="col-md-6 mb-3">
                <label>Color</label>
                <input type="text" name="color" class="form-control" required>
            </div>

            <div class="col-md-6 mb-3">
                <label>Tipo de vehículo</label>
                <select name="tipov" class="form-control">
                    <option value="Vehiculo">Automovil</option>
                    <option value="Motocicleta">Motocicleta</option>
                   
                </select>
            </div>

        </div>

        <button type="submit" class="btn btn-light w-100">Registrar vehículo</button>
    </form>

    <!-- ========== TABLA DE VEHÍCULOS ========== -->
    <div class="table-responsive mt-4">
        <table class="table table-dark table-striped">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Placa</th>
                    <th>Marca</th>
                    <th>Color</th>
                    <th>Tipo</th>
                    <th>Acción</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="v" items="${vehiculos}">
                    <tr>
                        <td>${v.id_vehiculo}</td>
                        <td>${v.placa}</td>
                        <td>${v.marca}</td>
                        <td>${v.color}</td>
                         <td>${v.tipov}</td>

                        <td>
                            <a href="editarVehiculo?id=${v.id_vehiculo}" class="btn btn-warning btn-sm">Editar</a>
                            <a href="vehiculoEliminar?id=${v.id_vehiculo}" class="btn btn-danger btn-sm" onclick="return confirm('¿Eliminar vehículo?');">Eliminar</a>
                        
                        </td>
                        
                    </tr>
                </c:forEach>

                <c:if test="${empty vehiculos}">
                    <tr>
                        <td colspan="6" class="text-center text-white">No tienes vehículos registrados</td>
                    </tr>
                </c:if>

            </tbody>
        </table>
    </div>

    <a href="dashboard.jsp" class="btn btn-light w-100 mt-3">Regresar</a>

</div>

</body>
</html>
