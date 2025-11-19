package controlador;

import dao.VehiculoDAO;
import modelo.Vehiculo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/editarVehiculo")
public class EditarVehiculoServlet extends HttpServlet {

    // GET -> cargar datos y mostrar editarVehiculo.jsp
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        if (idStr == null) {
            response.sendRedirect(request.getContextPath() + "/vehiculo");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            VehiculoDAO dao = new VehiculoDAO();
            Vehiculo v = dao.findById(id);
            if (v == null) {
                response.sendRedirect(request.getContextPath() + "/vehiculo");
                return;
            }
            request.setAttribute("vehiculo", v);
            request.getRequestDispatcher("/editarVehiculo.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    // POST -> recibir cambios y actualizar
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id_vehiculo");
        if (idStr == null) {
            response.sendRedirect(request.getContextPath() + "/vehiculo");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            String placa = request.getParameter("placa");
            String marca = request.getParameter("marca");
            String color = request.getParameter("color");
            String tipov = request.getParameter("tipov");

            Vehiculo v = new Vehiculo();
            v.setId_vehiculo(id);
            v.setPlaca(placa);
            v.setMarca(marca);
            v.setColor(color);
            v.setTipov(tipov);

            VehiculoDAO dao = new VehiculoDAO();
            boolean ok = dao.actualizar(v);
            if (ok) {
                response.sendRedirect(request.getContextPath() + "/vehiculo?msg=actualizado");
            } else {
                request.setAttribute("error", "No se pudo actualizar el vehículo");
                request.setAttribute("vehiculo", v);
                request.getRequestDispatcher("/editarVehiculo.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
