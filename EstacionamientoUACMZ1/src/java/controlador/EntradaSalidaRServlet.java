package controlador;
import dao.EspacioDAO;
import dao.RegistroDAO;
import dao.VehiculoDAO;
 import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EntradaSalidaRServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idUsuario = (int) request.getSession().getAttribute("id_usuario");

            // Cargar vehículos del usuario
            VehiculoDAO dao = new VehiculoDAO();
            request.setAttribute("vehiculos", dao.listarTodos(idUsuario));

            // Cargar espacios
            EspacioDAO espdao = new EspacioDAO();
            request.setAttribute("espacios", espdao.listarTodos());

            // Ir al JSP
            request.getRequestDispatcher("espacios.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Error cargando espacios", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idVehiculo = Integer.parseInt(request.getParameter("idVehiculo"));
            int idEspacio = Integer.parseInt(request.getParameter("idEspacio"));

            RegistroDAO rdao = new RegistroDAO();
            EspacioDAO espdao = new EspacioDAO();

            // Crear entrada
            //rdao.crearEntrada(idVehiculo, idEspacio);

            // Cambiar estado del espacio a ocupado
            espdao.ocuparEspacio(idEspacio);

            response.sendRedirect("listarRegistros");

        } catch (Exception e) {
            throw new ServletException("Error registrando entrada", e);
        }
    }
}
