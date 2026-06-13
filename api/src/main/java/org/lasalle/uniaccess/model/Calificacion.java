package org.lasalle.uniaccess.model;

public class Calificacion {
    private int idCalificacion;
    private int idAlumno;
    private int idMateria;
    private double calificacion;
    private String periodo;

    public Calificacion() {}

    public Calificacion(int idCalificacion, int idAlumno, int idMateria, double calificacion, String periodo) {
        this.idCalificacion = idCalificacion;
        this.idAlumno = idAlumno;
        this.idMateria = idMateria;
        this.calificacion = calificacion;
        this.periodo = periodo;
    }

    public int getIdCalificacion() { return idCalificacion; }
    public void setIdCalificacion(int idCalificacion) { this.idCalificacion = idCalificacion; }
    public int getIdAlumno() { return idAlumno; }
    public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }
    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }
    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
}
