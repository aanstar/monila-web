package co.com.monila.servlet;

import co.com.monila.dao.PerfilDAO;
import co.com.monila.modelo.Perfil;
import co.com.monila.util.Validador;
import java.io.IOException;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Edición de un usuario (solo administrador).
 * GET  /perfiles/editar?id=5 -> carga el formulario con los datos actuales.
 * POST /perfiles/editar      -> guarda los cambios.
 */
@WebServlet("/perfiles/editar")
public class PerfilEditarServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/vistas/editar.jsp";
    private final PerfilDAO perfilDAO = new PerfilDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = entero(request.getParameter("id"));
        try {
            Perfil perfil = perfilDAO.buscarPorId(id);
            if (perfil == null) {
                response.sendRedirect(request.getContextPath() + "/perfiles?msg=noexiste");
                return;
            }
            request.setAttribute("formulario", perfil);
            request.getRequestDispatcher(VISTA).forward(request, response);
        } catch (SQLException e) {
            log("Error al cargar el perfil " + id, e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Perfil actual = (Perfil) request.getSession().getAttribute("perfil");

        Perfil formulario = new Perfil();
        formulario.setIdPerfil(entero(request.getParameter("id")));
        formulario.setNombre(valor(request, "nombre"));
        formulario.setTelefono(valor(request, "telefono"));
        formulario.setRol(valor(request, "rol"));
        formulario.setActivo("1".equals(request.getParameter("estado")));
        formulario.setCedula(valor(request, "cedula"));
        formulario.setCorreo(valor(request, "correo"));

        // El administrador no puede quitarse a sí mismo el rol ni desactivarse.
        if (actual != null && actual.getIdPerfil() == formulario.getIdPerfil()) {
            formulario.setRol(Perfil.ROL_ADMINISTRADOR);
            formulario.setActivo(true);
        }

        Map<String, String> errores = new LinkedHashMap<>();
        if (!Validador.nombreValido(formulario.getNombre())) {
            errores.put("nombre", "Escribe el nombre completo (mínimo 3 caracteres).");
        }
        if (!Validador.telefonoValido(formulario.getTelefono())) {
            errores.put("telefono", "Escribe un celular colombiano de 10 dígitos que empiece por 3.");
        }
        if (!Validador.rolValido(formulario.getRol())) {
            errores.put("rol", "Selecciona un rol válido.");
        }

        if (errores.isEmpty()) {
            try {
                perfilDAO.actualizar(formulario);
                response.sendRedirect(request.getContextPath() + "/perfiles?msg=editado");
                return;
            } catch (SQLException e) {
                log("Error al actualizar el perfil " + formulario.getIdPerfil(), e);
                errores.put("general", "No pudimos guardar los cambios. Inténtalo de nuevo.");
            }
        }

        request.setAttribute("errores", errores);
        request.setAttribute("formulario", formulario);
        request.getRequestDispatcher(VISTA).forward(request, response);
    }

    private String valor(HttpServletRequest request, String campo) {
        String v = request.getParameter(campo);
        return v == null ? "" : v.trim();
    }

    private int entero(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
