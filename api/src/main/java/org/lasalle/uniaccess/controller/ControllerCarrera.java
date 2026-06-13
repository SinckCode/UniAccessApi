package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Carrera;

public class ControllerCarrera {

    public List<Carrera> getAll() throws SQLException {
        String sql = "SELECT * FROM carreras";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Carrera> lista = new ArrayList<>();
        while (rs.next()) {
            Carrera c = new Carrera();
            c.setIdCarrera(rs.getInt("id_carrera"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            c.setDuracionSemestres(rs.getInt("duracion_semestres"));
            c.setFacultad(rs.getString("facultad"));
            lista.add(c);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Carrera getById(int id) throws SQLException {
        String sql = "SELECT * FROM carreras WHERE id_carrera = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Carrera c = null;
        if (rs.next()) {
            c = new Carrera();
            c.setIdCarrera(rs.getInt("id_carrera"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            c.setDuracionSemestres(rs.getInt("duracion_semestres"));
            c.setFacultad(rs.getString("facultad"));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return c;
    }

    public Carrera save(Carrera c) throws SQLException {
        String sql = "INSERT INTO carreras (nombre, descripcion, duracion_semestres, facultad) VALUES (?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, c.getNombre());
        pstm.setString(2, c.getDescripcion());
        pstm.setInt(3, c.getDuracionSemestres());
        pstm.setString(4, c.getFacultad());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            c.setIdCarrera(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return c;
    }

    public Carrera update(Carrera c) throws SQLException {
        String sql = "UPDATE carreras SET nombre=?, descripcion=?, duracion_semestres=?, facultad=? WHERE id_carrera=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, c.getNombre());
        pstm.setString(2, c.getDescripcion());
        pstm.setInt(3, c.getDuracionSemestres());
        pstm.setString(4, c.getFacultad());
        pstm.setInt(5, c.getIdCarrera());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return c;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM carreras WHERE id_carrera = ?";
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
