package controlador;
 
import dao.EspacioDAO;
import dao.VehiculoDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import modelo.Usuario;
@WebServlet(name="AdminServlet", urlPatterns={"/AdminServlet"})
public class EspacioServlet extends HttpServlet {

    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            
            if ("crear_espacio".equals(action)) {
                String idEspacio = java.util.UUID.randomUUID().toString();
                int numero = Integer.parseInt(request.getParameter("numero"));
                String tipo = request.getParameter("tipo_espacio");
                java.sql.Connection c = dao.Conexion.getConnection();
                java.sql.PreparedStatement p = c.prepareStatement(
                        "INSERT INTO espacio (id_espacio,numero,estado,tipo_espacio) VALUES (?,?, 'Disponible', ?)"
                );
                p.setString(1, idEspacio);
                p.setInt(2, numero);
                 p.setString(3, tipo);
                p.executeUpdate();
                p.close();
                c.close();
                response.sendRedirect(request.getContextPath() + "/admin.jsp?msg=creado");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin.jsp");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

   @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession s = request.getSession(false);
        if (s == null || s.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario u = (Usuario) s.getAttribute("usuario");

        try {
            VehiculoDAO dao = new VehiculoDAO();
            EspacioDAO edao = new EspacioDAO();

            request.setAttribute("vehiculos", dao.listarTodos(u.getId_usuario()));
            request.setAttribute("espacios", edao.listarTodos());

            request.getRequestDispatcher("seleccionarEspacio.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}