package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Calificacion;

public class ControllerCalificacion {

    private Calificacion mapRow(ResultSet rs) throws SQLException {
        Calificacion c = new Calificacion();
        c.setIdCalificacion(rs.getInt("id_calificacion"));
        c.setIdAlumno(rs.getInt("id_alumno"));
        c.setIdMateria(rs.getInt("id_materia"));
        c.setCalificacion(rs.getDouble("calificacion"));
        c.setPeriodo(rs.getString("periodo"));
        return c;
    }

    public List<Calificacion> getAll() throws SQLException {
        String sql = "SELECT * FROM calificaciones";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Calificacion> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapRow(rs));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Calificacion getById(int id) throws SQLException {
        String sql = "SELECT * FROM calificaciones WHERE id_calificacion = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Calificacion c = null;
        if (rs.next()) {
            c = mapRow(rs);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return c;
    }

    public List<Calificacion> getByAlumno(int idAlumno) throws SQLException {
        String sql = "SELECT * FROM calificaciones WHERE id_alumno = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, idAlumno);
        ResultSet rs = pstm.executeQuery();

        List<Calificacion> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapRow(rs));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Calificacion save(Calificacion c) throws SQLException {
        String sql = "INSERT INTO calificaciones (id_alumno, id_materia, calificacion, periodo) VALUES (?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setInt(1, c.getIdAlumno());
        pstm.setInt(2, c.getIdMateria());
        pstm.setDouble(3, c.getCalificacion());
        pstm.setString(4, c.getPeriodo());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            c.setIdCalificacion(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return c;
    }

    public Calificacion update(Calificacion c) throws SQLException {
        String sql = "UPDATE calificaciones SET id_alumno=?, id_materia=?, calificacion=?, periodo=? WHERE id_calificacion=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setInt(1, c.getIdAlumno());
        pstm.setInt(2, c.getIdMateria());
        pstm.setDouble(3, c.getCalificacion());
        pstm.setString(4, c.getPeriodo());
        pstm.setInt(5, c.getIdCalificacion());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return c;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM calificaciones WHERE id_calificacion = ?";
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
