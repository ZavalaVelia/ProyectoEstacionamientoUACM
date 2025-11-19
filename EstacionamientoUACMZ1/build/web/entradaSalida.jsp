
<%-- 
    Document   : entradaSalida
    Created on : Nov 14, 2025, 2:46:10 PM
    Author     : velia
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, modelo.*, dao.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Entradas y Salidas</title>

    <link rel="stylesheet" 
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="css/estilos.css">
</head>

<body class="body-entrada">

<jsp:include page="navbar.jsp"></jsp:include>

<div class="contenedor-glass">

    <h2 class="texto-blanco text-center mb-4">
        Registro de Entradas y Salidas
    </h2>

    <%
        String accion = request.getParameter("accion");

        List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculo");
        List<Espacio> espaciosDisponibles = (List<Espacio>) request.getAttribute("espaciosDisponibles");
        List<Registro> registros = (List<Registro>) request.getAttribute("registros");
    %>

    <!-- FORMULARIO -->
    <form action="control" method="POST" class="mt-3">

        <!-- VEHÍCULO -->
        <select name="id_vehiculo" class="form-control mb-3"
             <%= ("salida".equals(accion)) ? "" : "required" %> >

            <option value="">Seleccione vehículo...</option>

            <%
                if (vehiculos != null) {
                    for (Vehiculo v : vehiculos) {
            %>
                        <option value="<%= v.getId_vehiculo() %>">
                            <%= v.getPlaca() %> - <%= v.getMarca() %>
                        </option>
            <%
                    }
                }
            %>
        </select>


        <!-- ESPACIO -->
        <select name="id_espacio" 
                class="form-select mb-3"
                <%= ("salida".equals(accion)) ? "" : "required" %> >

            <%
                if (espaciosDisponibles != null) {
                    for (Espacio e : espaciosDisponibles) {
            %>
                        <option value="<%= e.getId_espacio() %>">
                            Espacio <%= e.getNumero() %> - <%= e.getTipo_espacio() %>
                        </option>
            <%
                    }
                }
            %>
        </select>

        <!-- ID REGISTRO PARA SALIDA -->
        <label class="texto-blanco">ID Registro (salida):</label>
        <input name="id_registro" type="number" 
               placeholder="Solo para salida" 
               class="form-control mb-3">

        <!-- BOTONES -->
        <button class="btn btn-guinda w-100 mt-2" name="accion" value="entrada">
            Registrar Entrada
        </button>

        <button class="btn btn-light w-100 mt-2" name="accion" value="salida">
            Registrar Salida
        </button>
    </form>

    <a href="dashboard.jsp" class="btn btn-light w-100 mt-3">Regresar</a>

</div>

<!-- TABLA DE REGISTROS -->
<div class="container mt-5">
    <table class="table table-dark table-striped">
        <thead>
            <tr>
                <th>ID Registro</th>
                <th>Vehículo</th>
                <th>Espacio</th>
                <th>Entrada</th>
                <th>Salida</th>
            </tr>
        </thead>

        <tbody>

        <%
            if (registros != null) {
                for (Registro r : registros) {
        %>

            <tr>
                <td><%= r.getId_registro() %></td>

                <!-- Vehículo -->
                <td>
                    <%
                        Vehiculo v = r.getVehiculo();
                        if (v != null) {
                    %>
                        <%= v.getPlaca() %> - <%= v.getColor() %>
                    <%
                        } else {
                    %>
                        ID: <%= r.getId_vehiculo() %>
                    <%
                        }
                    %>
                </td>

                <!-- Espacio -->
                <td>
                    <%
                        Espacio e = r.getEspacio();
                        if (e != null) {
                    %>
                        Esp <%= e.getNumero() %> - <%= e.getEstado() %>
                    <%
                        } else {
                    %>
                        ID: <%= r.getId_espacio() %>
                    <%
                        }
                    %>
                </td>

                <td><%= r.getFecha_entrada() %></td>
                <td>
                    <%
                        if (r.getFecha_salida() != null) {
                    %>
                        <%= r.getFecha_salida() %>
                    <%
                        } else {
                    %>
                        —
                    <%
                        }
                    %>
                </td>

            </tr>

        <%
                }
            }
        %>

        </tbody>
    </table>
</div>

</body>
</html>
