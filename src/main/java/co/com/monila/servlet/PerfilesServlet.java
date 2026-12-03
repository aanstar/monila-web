package co.com.monila.servlet;

import co.com.monila.dao.PerfilDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Listado de usuarios (solo administrador).
 * GET /perfiles?buscar=texto -> el parámetro "buscar" filtra por nombre, cédula o correo.
 */
@WebServlet("/perfiles")
public class PerfilesServlet extends HttpServlet {

    private final PerfilDAO perfilDAO = new PerfilDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String buscar = request.getParameter("buscar");
        try {
            request.setAttribute("perfiles", perfilDAO.listar(buscar));
        } catch (SQLException e) {
            log("Error al listar perfiles", e);
            request.setAttribute("error", "No pudimos cargar la lista de usuarios.");
        }
        request.setAttribute("buscar", buscar == null ? "" : buscar.trim());
        request.getRequestDispatcher("/WEB-INF/vistas/perfiles.jsp").forward(request, response);
    }
}
