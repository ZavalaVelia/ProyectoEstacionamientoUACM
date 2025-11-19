<%-- 
    Document   : navbar
    Created on : Nov 16, 2025, 10:55:50 AM
    Author     : velia
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>

<nav class="navbar navbar-expand-lg navbar-dark barra-guinda">
    <div class="container-fluid">

        <a class="navbar-brand texto-blanco" href="dashboard.jsp">
            Estacionamiento UACM
        </a>
<c:if test="${not empty nombreUsuario}">
    <p style="float:right; font-weight:bold;">
        Bienvenido, ${nombre}
    </p>
</c:if>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menu"
                aria-controls="menu" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="menu">
            <ul class="navbar-nav ms-auto">

                <li class="nav-item">
                    <a class="nav-link texto-blanco" href="vehiculos.jsp">Vehículos</a>
                </li>
                 <li class="nav-item">
                    <a class="nav-link texto-blanco" href="espacios.jsp">Elegir espacio</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link texto-blanco" href="entradaSalida.jsp">Entradas/Salidas</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link texto-blanco" href="LoginServlet?action=logout">Cerrar sesion</a>
                </li>

            </ul>
        </div>

    </div>
</nav>
