package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.Fighters;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FightersDao {

    public List<Fighters> findAll() throws SQLException {
        String sql = "SELECT id, hero_id, fight_id FROM fighters";
        List<Fighters> result = new ArrayList<>();
        try(Connection c = ConnectionManager.getConnection();
            Statement stmt = c.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<Fighters> findById(int id) throws SQLException{
        String sql = "SELECT id, hero_id, fight_id FROM fighters " +
                " WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps =c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert(Fighters fighters) throws SQLException {
        String sql = "INSERT INTO fighters (hero_id, fight_id) VALUES (?, ?)";
        try(Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, fighters.getHeroId());
            ps.setInt(2, fighters.getFightId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    fighters.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update(Fighters fighters) throws SQLException {
        String sql = "UPDATE fighters SET hero_id = ?, fight_id = ? " +
                " WHERE id = ?";
        try(Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, fighters.getHeroId());
            ps.setInt(2, fighters.getFightId());
            ps.setInt(3, fighters.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM fighters WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Fighters mapRow(ResultSet rs) throws SQLException {
        return new Fighters(
                rs.getInt("id"),
                rs.getInt("hero_id"),
                rs.getInt("fight_id")
        );
    }
}
