package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="LoginServlet", urlPatterns={"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        System.out.println("==== Entrando al LoginServlet ====");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");
        
        try {
            UsuarioDAO udao = new UsuarioDAO();
            Usuario u = udao.findByCorreo(correo);
            if (u != null && contrasena.equals(u.getContrasena())) {
                HttpSession ses = request.getSession();
                ses.setAttribute("usuario", u);
                ses.setAttribute("nombre", u.getNombre());
                response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
                
                return;
            } else {
                request.setAttribute("error", "Credenciales inválidas");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        // logout
        String action = request.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession s = request.getSession(false);
            if (s != null) s.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
