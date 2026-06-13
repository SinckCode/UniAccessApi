package org.lasalle.uniaccess.model;

public class Staff {
    private int idStaff;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String area;
    private String puesto;
    private String correo;
    private String telefono;

    public Staff() {}

    public Staff(int idStaff, String nombre, String apellidoPaterno, String apellidoMaterno,
                 String area, String puesto, String correo, String telefono) {
        this.idStaff = idStaff;
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.area = area;
        this.puesto = puesto;
        this.correo = correo;
        this.telefono = telefono;
    }

    public int getIdStaff() { return idStaff; }
    public void setIdStaff(int idStaff) { this.idStaff = idStaff; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }
    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
