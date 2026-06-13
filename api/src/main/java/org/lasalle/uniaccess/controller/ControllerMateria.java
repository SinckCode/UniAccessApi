package org.lasalle.uniaccess.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.lasalle.uniaccess.connection.ConnectionMysql;
import org.lasalle.uniaccess.model.Materia;

public class ControllerMateria {

    private Materia mapRow(ResultSet rs) throws SQLException {
        Materia m = new Materia();
        m.setIdMateria(rs.getInt("id_materia"));
        m.setNombre(rs.getString("nombre"));
        m.setClave(rs.getString("clave"));
        m.setCreditos(rs.getInt("creditos"));
        m.setSemestre(rs.getInt("semestre"));
        m.setIdCarrera(rs.getInt("id_carrera"));
        m.setIdProfesor(rs.getInt("id_profesor"));
        m.setDiaSemana(rs.getString("dia_semana"));
        m.setHora(rs.getString("hora"));
        return m;
    }

    public List<Materia> getAll() throws SQLException {
        String sql = "SELECT * FROM materias";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();

        List<Materia> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapRow(rs));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return lista;
    }

    public Materia getById(int id) throws SQLException {
        String sql = "SELECT * FROM materias WHERE id_materia = ?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();

        Materia m = null;
        if (rs.next()) {
            m = mapRow(rs);
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return m;
    }

    public Materia save(Materia m) throws SQLException {
        String sql = "INSERT INTO materias (nombre, clave, creditos, semestre, id_carrera, id_profesor, dia_semana, hora) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, m.getNombre());
        pstm.setString(2, m.getClave());
        pstm.setInt(3, m.getCreditos());
        pstm.setInt(4, m.getSemestre());
        pstm.setInt(5, m.getIdCarrera());
        pstm.setInt(6, m.getIdProfesor());
        pstm.setString(7, m.getDiaSemana());
        pstm.setString(8, m.getHora());
        pstm.executeUpdate();

        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            m.setIdMateria(rs.getInt(1));
        }
        rs.close();
        pstm.close();
        connMysql.close();
        return m;
    }

    public Materia update(Materia m) throws SQLException {
        String sql = "UPDATE materias SET nombre=?, clave=?, creditos=?, semestre=?, id_carrera=?, id_profesor=?, dia_semana=?, hora=? WHERE id_materia=?";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, m.getNombre());
        pstm.setString(2, m.getClave());
        pstm.setInt(3, m.getCreditos());
        pstm.setInt(4, m.getSemestre());
        pstm.setInt(5, m.getIdCarrera());
        pstm.setInt(6, m.getIdProfesor());
        pstm.setString(7, m.getDiaSemana());
        pstm.setString(8, m.getHora());
        pstm.setInt(9, m.getIdMateria());
        pstm.executeUpdate();

        pstm.close();
        connMysql.close();
        return m;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM materias WHERE id_materia = ?";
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
