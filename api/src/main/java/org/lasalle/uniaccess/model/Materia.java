package org.lasalle.uniaccess.model;

public class Materia {
    private int idMateria;
    private String nombre;
    private String clave;
    private int creditos;
    private int semestre;
    private int idCarrera;
    private int idProfesor;

    public Materia() {}

    public Materia(int idMateria, String nombre, String clave, int creditos, int semestre,
                   int idCarrera, int idProfesor) {
        this.idMateria = idMateria;
        this.nombre = nombre;
        this.clave = clave;
        this.creditos = creditos;
        this.semestre = semestre;
        this.idCarrera = idCarrera;
        this.idProfesor = idProfesor;
    }

    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }
    public int getIdCarrera() { return idCarrera; }
    public void setIdCarrera(int idCarrera) { this.idCarrera = idCarrera; }
    public int getIdProfesor() { return idProfesor; }
    public void setIdProfesor(int idProfesor) { this.idProfesor = idProfesor; }
}
