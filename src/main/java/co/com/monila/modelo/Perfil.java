package co.com.monila.modelo;

import java.sql.Timestamp;

/**
 * Representa un registro de la tabla "perfiles" (usuario del sistema MONILA).
 */
public class Perfil {

    public static final String ROL_CLIENTE = "cliente";
    public static final String ROL_ADMINISTRADOR = "administrador";

    private int idPerfil;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correo;
    private String claveHash;
    private String rol;
    private boolean activo;
    private Timestamp fechaRegistro;

    public Perfil() {
        this.rol = ROL_CLIENTE;
        this.activo = true;
    }

    public int getIdPerfil() { return idPerfil; }
    public void setIdPerfil(int idPerfil) { this.idPerfil = idPerfil; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getClaveHash() { return claveHash; }
    public void setClaveHash(String claveHash) { this.claveHash = claveHash; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public Timestamp getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Timestamp fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public boolean esAdministrador() {
        return ROL_ADMINISTRADOR.equals(rol);
    }
}
