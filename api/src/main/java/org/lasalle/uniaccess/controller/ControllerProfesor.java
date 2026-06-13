package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Profesor;

public class ControllerProfesor {

    public List<Profesor> getAll() throws SQLException {
        String sql = "SELECT * FROM profesores";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Profesor> lista = new ArrayList<>();
        while (rs.next()) {
            Profesor p = new Profesor();
            p.setIdProfesor(rs.getInt("id_profesor"));
            p.setNombre(rs.getString("nombre"));
            p.setApellidoPaterno(rs.getString("apellido_paterno"));
            p.setApellidoMaterno(rs.getString("apellido_materno"));
            p.setCorreo(rs.getString("correo"));
            p.setTelefono(rs.getString("telefono"));
            p.setEspecialidad(rs.getString("especialidad"));
            p.setEstatus(rs.getString("estatus"));
            lista.add(p);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Profesor getById(int id) throws SQLException {
        String sql = "SELECT * FROM profesores WHERE id_profesor = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Profesor p = null;
        if (rs.next()) {
            p = new Profesor();
            p.setIdProfesor(rs.getInt("id_profesor"));
            p.setNombre(rs.getString("nombre"));
            p.setApellidoPaterno(rs.getString("apellido_paterno"));
            p.setApellidoMaterno(rs.getString("apellido_materno"));
            p.setCorreo(rs.getString("correo"));
            p.setTelefono(rs.getString("telefono"));
            p.setEspecialidad(rs.getString("especialidad"));
            p.setEstatus(rs.getString("estatus"));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return p;
    }

    public Profesor save(Profesor p) throws SQLException {
        String sql = "INSERT INTO profesores (nombre, apellido_paterno, apellido_materno, correo, telefono, especialidad, estatus) VALUES (?, ?, ?, ?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, p.getNombre());
        pstm.setString(2, p.getApellidoPaterno());
        pstm.setString(3, p.getApellidoMaterno());
        pstm.setString(4, p.getCorreo());
        pstm.setString(5, p.getTelefono());
        pstm.setString(6, p.getEspecialidad());
        pstm.setString(7, p.getEstatus());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            p.setIdProfesor(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return p;
    }

    public Profesor update(Profesor p) throws SQLException {
        String sql = "UPDATE profesores SET nombre=?, apellido_paterno=?, apellido_materno=?, correo=?, telefono=?, especialidad=?, estatus=? WHERE id_profesor=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, p.getNombre());
        pstm.setString(2, p.getApellidoPaterno());
        pstm.setString(3, p.getApellidoMaterno());
        pstm.setString(4, p.getCorreo());
        pstm.setString(5, p.getTelefono());
        pstm.setString(6, p.getEspecialidad());
        pstm.setString(7, p.getEstatus());
        pstm.setInt(8, p.getIdProfesor());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return p;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM profesores WHERE id_profesor = ?";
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
