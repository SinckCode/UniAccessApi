package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Directivo;

public class ControllerDirectivo {

    public List<Directivo> getAll() throws SQLException {
        String sql = "SELECT * FROM directivos";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Directivo> lista = new ArrayList<>();
        while (rs.next()) {
            Directivo d = new Directivo();
            d.setIdDirectivo(rs.getInt("id_directivo"));
            d.setNombre(rs.getString("nombre"));
            d.setApellidoPaterno(rs.getString("apellido_paterno"));
            d.setApellidoMaterno(rs.getString("apellido_materno"));
            d.setPuesto(rs.getString("puesto"));
            d.setCorreo(rs.getString("correo"));
            d.setTelefono(rs.getString("telefono"));
            lista.add(d);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Directivo getById(int id) throws SQLException {
        String sql = "SELECT * FROM directivos WHERE id_directivo = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Directivo d = null;
        if (rs.next()) {
            d = new Directivo();
            d.setIdDirectivo(rs.getInt("id_directivo"));
            d.setNombre(rs.getString("nombre"));
            d.setApellidoPaterno(rs.getString("apellido_paterno"));
            d.setApellidoMaterno(rs.getString("apellido_materno"));
            d.setPuesto(rs.getString("puesto"));
            d.setCorreo(rs.getString("correo"));
            d.setTelefono(rs.getString("telefono"));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return d;
    }

    public Directivo save(Directivo d) throws SQLException {
        String sql = "INSERT INTO directivos (nombre, apellido_paterno, apellido_materno, puesto, correo, telefono) VALUES (?, ?, ?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, d.getNombre());
        pstm.setString(2, d.getApellidoPaterno());
        pstm.setString(3, d.getApellidoMaterno());
        pstm.setString(4, d.getPuesto());
        pstm.setString(5, d.getCorreo());
        pstm.setString(6, d.getTelefono());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            d.setIdDirectivo(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return d;
    }

    public Directivo update(Directivo d) throws SQLException {
        String sql = "UPDATE directivos SET nombre=?, apellido_paterno=?, apellido_materno=?, puesto=?, correo=?, telefono=? WHERE id_directivo=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, d.getNombre());
        pstm.setString(2, d.getApellidoPaterno());
        pstm.setString(3, d.getApellidoMaterno());
        pstm.setString(4, d.getPuesto());
        pstm.setString(5, d.getCorreo());
        pstm.setString(6, d.getTelefono());
        pstm.setInt(7, d.getIdDirectivo());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return d;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM directivos WHERE id_directivo = ?";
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
