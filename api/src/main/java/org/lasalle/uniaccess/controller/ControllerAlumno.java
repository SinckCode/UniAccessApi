package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Alumno;

public class ControllerAlumno {

    public List<Alumno> getAll() throws SQLException {
        String sql = "SELECT * FROM alumnos";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Alumno> lista = new ArrayList<>();
        while (rs.next()) {
            Alumno a = new Alumno();
            a.setIdAlumno(rs.getInt("id_alumno"));
            a.setNombre(rs.getString("nombre"));
            a.setApellidoPaterno(rs.getString("apellido_paterno"));
            a.setApellidoMaterno(rs.getString("apellido_materno"));
            a.setMatricula(rs.getString("matricula"));
            a.setCorreo(rs.getString("correo"));
            a.setTelefono(rs.getString("telefono"));
            a.setSemestre(rs.getInt("semestre"));
            a.setIdCarrera(rs.getInt("id_carrera"));
            a.setFechaIngreso(rs.getString("fecha_ingreso"));
            a.setEstatus(rs.getString("estatus"));
            lista.add(a);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Alumno getById(int id) throws SQLException {
        String sql = "SELECT * FROM alumnos WHERE id_alumno = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Alumno a = null;
        if (rs.next()) {
            a = new Alumno();
            a.setIdAlumno(rs.getInt("id_alumno"));
            a.setNombre(rs.getString("nombre"));
            a.setApellidoPaterno(rs.getString("apellido_paterno"));
            a.setApellidoMaterno(rs.getString("apellido_materno"));
            a.setMatricula(rs.getString("matricula"));
            a.setCorreo(rs.getString("correo"));
            a.setTelefono(rs.getString("telefono"));
            a.setSemestre(rs.getInt("semestre"));
            a.setIdCarrera(rs.getInt("id_carrera"));
            a.setFechaIngreso(rs.getString("fecha_ingreso"));
            a.setEstatus(rs.getString("estatus"));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return a;
    }

    private String generarMatricula() {
        int anio = Year.now().getValue();
        int sufijo = 10000 + new Random().nextInt(90000);
        return "A" + anio + sufijo;
    }

    public Alumno save(Alumno a) throws SQLException {
        if (a.getMatricula() == null || a.getMatricula().isBlank()) {
            a.setMatricula(generarMatricula());
        }

        String sql = "INSERT INTO alumnos (nombre, apellido_paterno, apellido_materno, matricula, correo, telefono, semestre, id_carrera, fecha_ingreso, estatus) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, a.getNombre());
        pstm.setString(2, a.getApellidoPaterno());
        pstm.setString(3, a.getApellidoMaterno());
        pstm.setString(4, a.getMatricula());
        pstm.setString(5, a.getCorreo());
        pstm.setString(6, a.getTelefono());
        pstm.setInt(7, a.getSemestre());
        pstm.setInt(8, a.getIdCarrera());
        pstm.setString(9, a.getFechaIngreso());
        pstm.setString(10, a.getEstatus());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            a.setIdAlumno(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return a;
    }

    public Alumno update(Alumno a) throws SQLException {
        String sql = "UPDATE alumnos SET nombre=?, apellido_paterno=?, apellido_materno=?, matricula=?, correo=?, telefono=?, semestre=?, id_carrera=?, fecha_ingreso=?, estatus=? WHERE id_alumno=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, a.getNombre());
        pstm.setString(2, a.getApellidoPaterno());
        pstm.setString(3, a.getApellidoMaterno());
        pstm.setString(4, a.getMatricula());
        pstm.setString(5, a.getCorreo());
        pstm.setString(6, a.getTelefono());
        pstm.setInt(7, a.getSemestre());
        pstm.setInt(8, a.getIdCarrera());
        pstm.setString(9, a.getFechaIngreso());
        pstm.setString(10, a.getEstatus());
        pstm.setInt(11, a.getIdAlumno());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return a;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM alumnos WHERE id_alumno = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return rows > 0;
    }
}
