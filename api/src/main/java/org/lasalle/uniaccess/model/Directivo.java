package org.lasalle.uniaccess.model;

public class Directivo {
    private int idDirectivo;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String puesto;
    private String correo;
    private String telefono;

    public Directivo() {}

    public Directivo(int idDirectivo, String nombre, String apellidoPaterno, String apellidoMaterno,
                     String puesto, String correo, String telefono) {
        this.idDirectivo = idDirectivo;
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.puesto = puesto;
        this.correo = correo;
        this.telefono = telefono;
    }

    public int getIdDirectivo() { return idDirectivo; }
    public void setIdDirectivo(int idDirectivo) { this.idDirectivo = idDirectivo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }
    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
