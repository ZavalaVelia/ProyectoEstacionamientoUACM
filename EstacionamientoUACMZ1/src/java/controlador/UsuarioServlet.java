package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="UsuarioServlet", urlPatterns={"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String tipo = request.getParameter("tipo");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        try {
           
            Usuario u = new Usuario();
            u.setNombre(nombre);
            u.setTipo(tipo);
            u.setCorreo(correo);
            u.setContrasena(contrasena);

            UsuarioDAO dao = new UsuarioDAO();

            boolean ok = dao.crearUsuario(u);

            if (ok) {
                response.sendRedirect("login.jsp?msg=registered");
            } else {
                request.setAttribute("error", "No se pudo registrar");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
