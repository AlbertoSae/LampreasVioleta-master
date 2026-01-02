package dao;

import db.Db;
import model.Comercial;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComercialDAO {

    private static final String INSERT_SQL = "INSERT INTO comercial (id, nombre, comision) VALUES (?, ?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT id, nombre, comision FROM comercial WHERE id = ?";
    private static final String SELECT_ALL_SQL = "SELECT id, nombre, comision FROM comercial ORDER BY id";
    private static final String DELETE_SQL = "DELETE FROM comercial WHERE id = ?";
    private static final String SEARCH_SQL = """
                    SELECT id, nombre, comision
                    FROM comercial
                    WHERE CAST(id AS TEXT) ILIKE ? 
                        OR nombre ILIKE ?  
                    ORDER BY id                    
                    """;

    public void insert(Comercial c) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, c.getId());
            ps.setString(2, c.getNombre());
            ps.setDouble(3, c.getComision());
            ps.executeUpdate();
        }
    }

    public Comercial findById(int id) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
                return null;
            }
        }
    }

    public List<Comercial> findAll() throws SQLException {
        List<Comercial> out = new ArrayList<>();
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(mapRow(rs));
            }
        }
        return out;
    }

    public void delete(int id) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Comercial mapRow(ResultSet rs) throws SQLException {
        return new Comercial(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getDouble("comision")
        );
    }
}