package com.hero.dao;

import com.hero.db.ConnectionManager;
import com.hero.model.EpicFight;
import com.hero.model.SuperPowers;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EpicFightDao {

    public List<EpicFight> findAll() throws SQLException {
        String sql = "SELECT id, name, date_fight, place, result_fight FROM epic_fight";
        List<EpicFight> result = new ArrayList<>();

        try (Connection c = ConnectionManager.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) result.add(mapRow(rs));
        }
        return result;
    }

    public Optional<EpicFight> findById(int id) throws SQLException {
        String sql = "SELECT id, name, date_fight, place, result_fight FROM epic_fight " +
                "WHERE id=?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public int insert(EpicFight epicFight) throws SQLException {
        String sql = "INSERT INTO epic_fight (name, date_fight, place, result_fight) VAlUES (?, ?, ?, ?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, epicFight.getName());
            ps.setObject(2, epicFight.getDateFight());
            ps.setString(3, epicFight.getPlace());
            ps.setString(4, epicFight.getResultFight());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    epicFight.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить ключ");
        }
    }

    public boolean update(EpicFight epicFight) throws SQLException {
        String sql = "UPDATE epic_fight SET name = ?, date_fight = ?, place = ?, result_fight = ? WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, epicFight.getName());
            ps.setObject(2, epicFight.getDateFight());
            ps.setString(3, epicFight.getPlace());
            ps.setString(4, epicFight.getResultFight());
            ps.setInt(5, epicFight.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete (int id) throws SQLException {
        String sql = "DELETE FROM epic_fight WHERE id = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private EpicFight mapRow(ResultSet rs) throws SQLException {
        return new EpicFight(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getObject("date_fight", LocalDate.class),
                rs.getString("place"),
                rs.getString("result_fight")
        );
    }
}
