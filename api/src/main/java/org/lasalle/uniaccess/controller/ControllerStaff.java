package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Staff;

public class ControllerStaff {

    public List<Staff> getAll() throws SQLException {
        String sql = "SELECT * FROM staff";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Staff> lista = new ArrayList<>();
        while (rs.next()) {
            Staff s = new Staff();
            s.setIdStaff(rs.getInt("id_staff"));
            s.setNombre(rs.getString("nombre"));
            s.setApellidoPaterno(rs.getString("apellido_paterno"));
            s.setApellidoMaterno(rs.getString("apellido_materno"));
            s.setArea(rs.getString("area"));
            s.setPuesto(rs.getString("puesto"));
            s.setCorreo(rs.getString("correo"));
            s.setTelefono(rs.getString("telefono"));
            lista.add(s);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Staff getById(int id) throws SQLException {
        String sql = "SELECT * FROM staff WHERE id_staff = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Staff s = null;
        if (rs.next()) {
            s = new Staff();
            s.setIdStaff(rs.getInt("id_staff"));
            s.setNombre(rs.getString("nombre"));
            s.setApellidoPaterno(rs.getString("apellido_paterno"));
            s.setApellidoMaterno(rs.getString("apellido_materno"));
            s.setArea(rs.getString("area"));
            s.setPuesto(rs.getString("puesto"));
            s.setCorreo(rs.getString("correo"));
            s.setTelefono(rs.getString("telefono"));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return s;
    }

    public Staff save(Staff s) throws SQLException {
        String sql = "INSERT INTO staff (nombre, apellido_paterno, apellido_materno, area, puesto, correo, telefono) VALUES (?, ?, ?, ?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, s.getNombre());
        pstm.setString(2, s.getApellidoPaterno());
        pstm.setString(3, s.getApellidoMaterno());
        pstm.setString(4, s.getArea());
        pstm.setString(5, s.getPuesto());
        pstm.setString(6, s.getCorreo());
        pstm.setString(7, s.getTelefono());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            s.setIdStaff(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return s;
    }

    public Staff update(Staff s) throws SQLException {
        String sql = "UPDATE staff SET nombre=?, apellido_paterno=?, apellido_materno=?, area=?, puesto=?, correo=?, telefono=? WHERE id_staff=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, s.getNombre());
        pstm.setString(2, s.getApellidoPaterno());
        pstm.setString(3, s.getApellidoMaterno());
        pstm.setString(4, s.getArea());
        pstm.setString(5, s.getPuesto());
        pstm.setString(6, s.getCorreo());
        pstm.setString(7, s.getTelefono());
        pstm.setInt(8, s.getIdStaff());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return s;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM staff WHERE id_staff = ?";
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
