package co.com.monila.filtro;

import co.com.monila.modelo.Perfil;
import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Protege las páginas privadas: exige sesión iniciada y, para /perfiles,
 * además el rol de administrador.
 */
@WebFilter(urlPatterns = {"/panel", "/perfiles", "/perfiles/*"})
public class AutenticacionFiltro implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest peticion = (HttpServletRequest) req;
        HttpServletResponse respuesta = (HttpServletResponse) resp;

        HttpSession sesion = peticion.getSession(false);
        Perfil perfil = (sesion == null) ? null : (Perfil) sesion.getAttribute("perfil");

        if (perfil == null) {
            respuesta.sendRedirect(peticion.getContextPath() + "/login");
            return;
        }

        String ruta = peticion.getServletPath();
        if (ruta.startsWith("/perfiles") && !perfil.esAdministrador()) {
            respuesta.sendError(HttpServletResponse.SC_FORBIDDEN, "Solo los administradores pueden entrar aquí.");
            return;
        }
        chain.doFilter(req, resp);
    }
}
