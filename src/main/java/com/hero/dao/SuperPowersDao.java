package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.SuperPowers;

import java.net.ConnectException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SuperPowersDao {

    public List<SuperPowers> findAll() throws SQLException {
        String sql = "SELECT id, name_power FROM super_powers";
        List<SuperPowers> result = new ArrayList<>();

        try (Connection c = ConnectionManager.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<SuperPowers> findById(int id) throws SQLException {
        String sql = "SELECT id, name_power FROM super_powers " +
                "WHERE id=?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert(SuperPowers superPowers) throws SQLException {
        String sql = "INSERT INTO super_powers (name_power) VAlUES (?)";
        try (Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, superPowers.getNamePower());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    superPowers.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update(SuperPowers superPowers) throws SQLException {
        String sql = "UPDATE super_powers SET name_power = ? WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, superPowers.getNamePower());
            ps.setInt(2, superPowers.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete (int id) throws SQLException {
        String sql = "DELETE FROM super_powers WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private SuperPowers mapRow(ResultSet rs) throws SQLException {
        return new SuperPowers(
                rs.getInt("id"),
                rs.getString("name_power")
        );
    }
}
