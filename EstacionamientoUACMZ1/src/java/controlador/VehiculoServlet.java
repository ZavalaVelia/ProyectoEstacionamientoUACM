package controlador;

import dao.VehiculoDAO;
import modelo.Vehiculo;
import modelo.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/vehiculo")
public class VehiculoServlet extends HttpServlet {

    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession s = request.getSession(false);
        if (s == null || s.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        Usuario u = (Usuario) s.getAttribute("usuario");

        String placa = request.getParameter("placa");
        String marca = request.getParameter("marca");
        String color = request.getParameter("color");
        String tipov = request.getParameter("tipov");

        try {
            Vehiculo v = new Vehiculo();
            v.setId_usuario(u.getId_usuario());
            v.setPlaca(placa);
            v.setMarca(marca);
            v.setColor(color);
            v.setTipov(tipov);

            VehiculoDAO dao = new VehiculoDAO();
            dao.crear(v);
            response.sendRedirect(request.getContextPath() + "/vehiculo"); // GET list
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession s = request.getSession(false);
        if (s == null || s.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        modelo.Usuario u = (modelo.Usuario) s.getAttribute("usuario");
        try {
            VehiculoDAO dao = new VehiculoDAO();
            request.setAttribute("vehiculos", dao.listarTodos(u.getId_usuario()));
            request.getRequestDispatcher("/vehiculos.jsp").forward(request, response);
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}

