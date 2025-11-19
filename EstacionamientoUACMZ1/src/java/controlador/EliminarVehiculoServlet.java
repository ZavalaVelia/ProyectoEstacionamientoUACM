package controlador;

import dao.VehiculoDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/vehiculoEliminar")
public class EliminarVehiculoServlet extends HttpServlet {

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
            dao.eliminar(id);
            response.sendRedirect(request.getContextPath() + "/vehiculo?msg=eliminado");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
