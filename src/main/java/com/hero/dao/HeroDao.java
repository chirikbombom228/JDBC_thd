package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.Hero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HeroDao {

    public List<Hero> findAll () throws SQLException {
        String sql = "SELECT id, enemy_id, headquarter_id, name, real_person, role_hero";
        List<Hero> result = new ArrayList<>();

        try (Connection c = ConnectionManager.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<Hero> findById (int id) throws SQLException {
        String sql = "SELECT id, enemy_id, headquarter_id, name, real_person, role_hero FROM hero" +
                "WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert(Hero hero) throws SQLException {
        String sql = "INSERT INTO hero (enemy_id, headquarter_id, name, real_person, role_hero) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, hero.getEnemyId());
            ps.setInt(2, hero.getHeadquarterId());
            ps.setString(3, hero.getName());
            ps.setString(4, hero.getRealPerson());
            ps.setString(5, hero.getRoleHero());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    hero.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update (Hero hero) throws SQLException {
        String sql = "UPDATE hero SET enemy_id = ?, headquarter_id = ?, name = ?, real_person = ?, role_hero = ?" +
                "WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, hero.getEnemyId());
            ps.setInt(2, hero.getHeadquarterId());
            ps.setString(3, hero.getName());
            ps.setString(4, hero.getRealPerson());
            ps.setString(5, hero.getRoleHero());
            ps.setInt(6, hero.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete (int id) throws SQLException {
        String sql = "DELETE FROM hero WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Hero mapRow(ResultSet rs) throws SQLException {
        return new Hero(
                rs.getInt("id"),
                rs.getInt("enemy_id"),
                rs.getInt("headquarter_id"),
                rs.getString("name"),
                rs.getString("real_person"),
                rs.getString("role_hero")
        );
    }
}
