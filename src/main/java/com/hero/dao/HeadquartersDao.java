package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.EpicFight;
import com.hero.model.Headquarters;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HeadquartersDao {

    public List<Headquarters> findAll() throws SQLException {
        String sql = "SELECT id, type_hq, adress, security_level FROM headquarters";
        List<Headquarters> result = new ArrayList<>();

        try (Connection c = ConnectionManager.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<Headquarters> findById(int id) throws SQLException {
        String sql = "SELECT id, type_hq, adress, security_level FROM headquarters" +
                "WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert (Headquarters headquarters) throws SQLException {
        String sql = "INSERT INTO headquarters (type_hq, adress, security_level) VALUES (?, ?, ?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, headquarters.getTypeHq());
            ps.setString(2, headquarters.getAddress());
            ps.setString(3, headquarters.getSecurityLevel());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    headquarters.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update(Headquarters headquarters) throws SQLException {
        String sql = "UPDATE headquarters SET type_hq = ?, adress = ?, security_level = ? WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, headquarters.getTypeHq());
            ps.setString(2, headquarters.getAddress());
            ps.setString(3, headquarters.getSecurityLevel());
            ps.setInt(4, headquarters.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM headquarters WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Headquarters mapRow(ResultSet rs) throws SQLException {
        return new Headquarters(
                rs.getInt("id"),
                rs.getString("type_hq"),
                rs.getString("adress"),
                rs.getString("security_level")
        );
    }
}
