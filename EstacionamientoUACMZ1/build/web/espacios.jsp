<%-- 
    Document   : espacios
    Created on : Nov 18, 2025, 2:07:43 AM
    Author     : velia
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Registrar Entrada</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body class="body-index">

    <!-- Navbar -->
    <jsp:include page="navbar.jsp" />

    <div class="contenedor-glass">
        <h2 class="mb-4 text-center titulo-guinda">Elegir espacio</h2>

        <form method="post" action="EntradaSalidaServlet" class="row g-3">

            <!-- SELECT DE VEHÍCULOS -->
            <div class="col-md-6">
                <label class="form-label texto-guinda fw-bold">Vehículo</label>
                <select name="vehiculo" class="form-select border-guinda" required>
                    <c:forEach var="v" items="${vehiculos}">
                        <option value="${v.id_vehiculo}">
                            <!-- Mostrando ID del vehículo + placa -->
                            ID: ${v.id_vehiculo} - ${v.placa}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- SELECT DE ESPACIOS -->
            <div class="col-md-6">
                <label class="form-label texto-guinda fw-bold">Espacio</label>
                <select name="espacio" class="form-select border-guinda" required>
                    <c:forEach var="e" items="${espacios}">
                        <option value="${e.id_espacio}">
                            <!-- Mostrando ID del espacio + número + estado -->
                            ID: ${e.id_espacio} - Espacio ${e.numero} (${e.estado})
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="col-12 text-center mt-4">
                <button type="submit" class="btn btn-guinda px-4">
                    Registrar entrada
                </button>
            </div>
        </form>
    </div>

</body>
</html>

