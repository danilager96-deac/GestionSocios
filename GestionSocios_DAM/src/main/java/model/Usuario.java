package model;

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String hashedPassword;
    private String rol;

    public Usuario() {}

    public Usuario(int id, String nombreUsuario, String hashedPassword, String rol) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.hashedPassword = hashedPassword;
        this.rol = rol;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getHashedPassword() { return hashedPassword; }
    public void setHashedPassword(String hashedPassword) { this.hashedPassword = hashedPassword; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
