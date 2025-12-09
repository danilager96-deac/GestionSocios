package model;

import java.time.LocalDate;

public class Socio {
    private int id;
    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String email;
    private LocalDate fechaAlta;
    private String estado;

    public Socio() {}

    public Socio(int id, String nombre, String apellidos, String dni,
                 String telefono, String email, LocalDate fechaAlta, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.fechaAlta = fechaAlta;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
