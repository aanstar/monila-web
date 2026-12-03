package co.com.monila.servlet;

import co.com.monila.dao.PerfilDAO;
import co.com.monila.modelo.Perfil;
import co.com.monila.util.Seguridad;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Inicio de sesión.
 * GET  /login -> muestra el formulario (acepta ?registrado=1 y ?salio=1 para mostrar avisos).
 * POST /login -> verifica correo y contraseña y crea la sesión.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/vistas/login.jsp";
    private static final String ERROR_GENERICO = "Correo o contraseña incorrectos.";
    private final PerfilDAO perfilDAO = new PerfilDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        if (sesion != null && sesion.getAttribute("perfil") != null) {
            response.sendRedirect(request.getContextPath() + "/panel");
            return;
        }
        request.getRequestDispatcher(VISTA).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String correo = request.getParameter("correo") == null ? "" : request.getParameter("correo").trim().toLowerCase();
        String clave = request.getParameter("clave") == null ? "" : request.getParameter("clave");

        try {
            Perfil perfil = perfilDAO.buscarPorCorreo(correo);
            boolean valido = perfil != null && perfil.isActivo()
                    && Seguridad.verificar(clave, perfil.getClaveHash());

            if (valido) {
                perfil.setClaveHash(null); // la sesión no necesita guardar el hash
                HttpSession sesion = request.getSession(true);
                request.changeSessionId();  // evita la fijación de sesión
                sesion.setAttribute("perfil", perfil);
                response.sendRedirect(request.getContextPath() + "/panel");
                return;
            }
            request.setAttribute("error", ERROR_GENERICO);
        } catch (SQLException e) {
            log("Error al iniciar sesión", e);
            request.setAttribute("error", "No pudimos iniciar sesión en este momento. Inténtalo más tarde.");
        }

        request.setAttribute("correoIngresado", correo);
        request.getRequestDispatcher(VISTA).forward(request, response);
    }
}
