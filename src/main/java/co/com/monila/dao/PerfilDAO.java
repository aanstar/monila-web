package co.com.monila.dao;

import co.com.monila.modelo.Perfil;
import co.com.monila.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla "perfiles" (JDBC con PreparedStatement).
 */
public class PerfilDAO {

    private static final String COLUMNAS =
            "id_perfil, nombre, cedula, telefono, correo, clave_hash, rol, estado, fecha_registro";

    /** CREATE: inserta un perfil y devuelve el id generado. */
    public int insertar(Perfil p) throws SQLException {
        String sql = "INSERT INTO perfiles (nombre, cedula, telefono, correo, clave_hash, rol, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCedula());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());
            ps.setString(5, p.getClaveHash());
            ps.setString(6, p.getRol());
            ps.setBoolean(7, p.isActivo());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                return claves.next() ? claves.getInt(1) : 0;
            }
        }
    }

    /** READ: busca por correo (para iniciar sesión). */
    public Perfil buscarPorCorreo(String correo) throws SQLException {
        return buscarUno("SELECT " + COLUMNAS + " FROM perfiles WHERE correo = ?", correo);
    }

    /** READ: busca por id (para editar). */
    public Perfil buscarPorId(int id) throws SQLException {
        return buscarUno("SELECT " + COLUMNAS + " FROM perfiles WHERE id_perfil = ?", id);
    }

    /** READ: lista todos los perfiles o filtra por nombre, cédula o correo. */
    public List<Perfil> listar(String filtro) throws SQLException {
        boolean hayFiltro = filtro != null && !filtro.isBlank();
        String sql = "SELECT " + COLUMNAS + " FROM perfiles"
                + (hayFiltro ? " WHERE nombre LIKE ? OR cedula LIKE ? OR correo LIKE ?" : "")
                + " ORDER BY id_perfil DESC";
        List<Perfil> lista = new ArrayList<>();
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (hayFiltro) {
                String patron = "%" + filtro.trim() + "%";
                ps.setString(1, patron);
                ps.setString(2, patron);
                ps.setString(3, patron);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    /** UPDATE: actualiza los datos editables de un perfil. */
    public boolean actualizar(Perfil p) throws SQLException {
        String sql = "UPDATE perfiles SET nombre = ?, telefono = ?, rol = ?, estado = ? WHERE id_perfil = ?";
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTelefono());
            ps.setString(3, p.getRol());
            ps.setBoolean(4, p.isActivo());
            ps.setInt(5, p.getIdPerfil());
            return ps.executeUpdate() > 0;
        }
    }

    /** DELETE: elimina un perfil por id. */
    public boolean eliminar(int id) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement("DELETE FROM perfiles WHERE id_perfil = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean existeCorreo(String correo) throws SQLException {
        return existe("SELECT 1 FROM perfiles WHERE correo = ?", correo);
    }

    public boolean existeCedula(String cedula) throws SQLException {
        return existe("SELECT 1 FROM perfiles WHERE cedula = ?", cedula);
    }

    // ---------- métodos privados de apoyo ----------

    private Perfil buscarUno(String sql, Object parametro) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setObject(1, parametro);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    private boolean existe(String sql, String valor) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, valor);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Perfil mapear(ResultSet rs) throws SQLException {
        Perfil p = new Perfil();
        p.setIdPerfil(rs.getInt("id_perfil"));
        p.setNombre(rs.getString("nombre"));
        p.setCedula(rs.getString("cedula"));
        p.setTelefono(rs.getString("telefono"));
        p.setCorreo(rs.getString("correo"));
        p.setClaveHash(rs.getString("clave_hash"));
        p.setRol(rs.getString("rol"));
        p.setActivo(rs.getBoolean("estado"));
        p.setFechaRegistro(rs.getTimestamp("fecha_registro"));
        return p;
    }
}
