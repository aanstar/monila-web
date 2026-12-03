package co.com.monila.servlet;

import co.com.monila.dao.PerfilDAO;
import co.com.monila.modelo.Perfil;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** POST /perfiles/eliminar -> elimina un usuario (solo administrador). Borrar nunca va por GET. */
@WebServlet("/perfiles/eliminar")
public class PerfilEliminarServlet extends HttpServlet {

    private final PerfilDAO perfilDAO = new PerfilDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String destino = "/perfiles?msg=";
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Perfil actual = (Perfil) request.getSession().getAttribute("perfil");

            if (actual != null && actual.getIdPerfil() == id) {
                destino += "propio";
            } else {
                destino += perfilDAO.eliminar(id) ? "eliminado" : "noexiste";
            }
        } catch (NumberFormatException e) {
            destino += "noexiste";
        } catch (SQLException e) {
            log("Error al eliminar el perfil", e);
            destino += "error";
        }
        response.sendRedirect(request.getContextPath() + destino);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/perfiles");
    }
}
