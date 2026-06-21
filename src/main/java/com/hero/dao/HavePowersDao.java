package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.Fighters;
import com.hero.model.HavePowers;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HavePowersDao {

    public List<HavePowers> findAll() throws SQLException {
        String sql = "SELECT id, power_id, hero_id, description_of_power FROM have_powers";
        List<HavePowers> result = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<HavePowers> findById(int id) throws SQLException{
        String sql = "SELECT id, power_id, hero_id, description_of_power FROM have_powers " +
                "WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps =c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert(HavePowers havePowers) throws SQLException {
        String sql = "INSERT INTO have_powers (power_id, hero_id, description_of_power) VALUES (?, ?, ?)";
        try(Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, havePowers.getPowerId());
            ps.setInt(2, havePowers.getHeroId());
            ps.setString(3, havePowers.getDescriptionOfPower());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    havePowers.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update(HavePowers havePowers) throws SQLException {
        String sql = "UPDATE have_powers SET power_id = ?, hero_id = ?, description_of_power = ?" +
                "WHERE id = ?";
        try(Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, havePowers.getPowerId());
            ps.setInt(2, havePowers.getHeroId());
            ps.setString(3, havePowers.getDescriptionOfPower());
            ps.setInt(4, havePowers.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM have_powers WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private HavePowers mapRow(ResultSet rs) throws SQLException {
        return new HavePowers(
                rs.getInt("id"),
                rs.getInt("power_id"),
                rs.getInt("hero_id"),
                rs.getString("description_of_power")
        );
    }
}
