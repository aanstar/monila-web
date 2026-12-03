package co.com.monila.servlet;

import co.com.monila.dao.PerfilDAO;
import co.com.monila.modelo.Perfil;
import co.com.monila.util.Seguridad;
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
 * Registro de clientes.
 * GET  /registro -> muestra el formulario.
 * POST /registro -> valida los datos, guarda el perfil y redirige al inicio de sesión.
 */
@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private static final String VISTA = "/WEB-INF/vistas/registro.jsp";
    private final PerfilDAO perfilDAO = new PerfilDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(VISTA).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombre = texto(request, "nombre");
        String cedula = texto(request, "cedula");
        String telefono = texto(request, "telefono");
        String correo = texto(request, "correo").toLowerCase();
        String clave = request.getParameter("clave") == null ? "" : request.getParameter("clave");
        String confirmacion = request.getParameter("confirmacion") == null ? "" : request.getParameter("confirmacion");

        Perfil formulario = new Perfil();
        formulario.setNombre(nombre);
        formulario.setCedula(cedula);
        formulario.setTelefono(telefono);
        formulario.setCorreo(correo);

        Map<String, String> errores = new LinkedHashMap<>();
        if (!Validador.nombreValido(nombre)) {
            errores.put("nombre", "Escribe tu nombre completo (mínimo 3 caracteres).");
        }
        if (!Validador.cedulaValida(cedula)) {
            errores.put("cedula", "La cédula debe tener entre 6 y 10 dígitos, sin puntos ni espacios.");
        }
        if (!Validador.telefonoValido(telefono)) {
            errores.put("telefono", "Escribe un celular colombiano de 10 dígitos que empiece por 3.");
        }
        if (!Validador.correoValido(correo)) {
            errores.put("correo", "Escribe un correo electrónico válido.");
        }
        if (!Validador.claveValida(clave)) {
            errores.put("clave", "La contraseña debe tener mínimo 8 caracteres, con mayúscula, minúscula y número.");
        }
        if (!clave.equals(confirmacion)) {
            errores.put("confirmacion", "Las contraseñas no coinciden.");
        }

        try {
            if (errores.isEmpty() && perfilDAO.existeCedula(cedula)) {
                errores.put("cedula", "Ya existe una cuenta con esa cédula.");
            }
            if (errores.isEmpty() && perfilDAO.existeCorreo(correo)) {
                errores.put("correo", "Ya existe una cuenta con ese correo.");
            }

            if (errores.isEmpty()) {
                formulario.setClaveHash(Seguridad.cifrar(clave));
                perfilDAO.insertar(formulario);
                response.sendRedirect(request.getContextPath() + "/login?registrado=1");
                return;
            }
        } catch (SQLException e) {
            log("Error al registrar el perfil", e);
            errores.put("general", "No pudimos completar el registro. Inténtalo de nuevo en unos minutos.");
        }

        request.setAttribute("errores", errores);
        request.setAttribute("formulario", formulario);
        request.getRequestDispatcher(VISTA).forward(request, response);
    }

    private String texto(HttpServletRequest request, String campo) {
        String valor = request.getParameter(campo);
        return valor == null ? "" : valor.trim();
    }
}
