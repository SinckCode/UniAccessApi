package org.lasalle.uniaccess.model;

public class Materia {
    private int idMateria;
    private String nombre;
    private String clave;
    private int creditos;
    private int semestre;
    private int idCarrera;
    private int idProfesor;
    private String diaSemana;
    private String hora;

    public Materia() {}

    public Materia(int idMateria, String nombre, String clave, int creditos, int semestre,
                   int idCarrera, int idProfesor, String diaSemana, String hora) {
        this.idMateria = idMateria;
        this.nombre = nombre;
        this.clave = clave;
        this.creditos = creditos;
        this.semestre = semestre;
        this.idCarrera = idCarrera;
        this.idProfesor = idProfesor;
        this.diaSemana = diaSemana;
        this.hora = hora;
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
    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String diaSemana) { this.diaSemana = diaSemana; }
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
}
