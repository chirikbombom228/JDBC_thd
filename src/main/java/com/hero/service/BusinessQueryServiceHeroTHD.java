package com.hero.service;

import com.hero.db.ConnectionManager;

import java.sql.*;

public class BusinessQueryServiceHeroTHD {

    //Top-3 hero by number of battles
    public void top3HeroByBattles() throws SQLException {
        System.out.println("=== Топ-3 героя по количеству битв ===");
        String sql = """
                select h.name, count(f.fight_id) as battle_c from hero h\s
                join fighters f on f.hero_id = h.id
                group by h.id, h.name
                order by count(*) desc\s
                limit 3;
                """;
        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.printf("%-20s %-10s", "Имя героя", "Количество его битв");
            System.out.println();
            while (rs.next()) {
                System.out.printf("%-20s %-10d",
                        rs.getString("name"),
                        rs.getInt("battle_c"));
                System.out.println();
            }
        }
        System.out.println();
    }

    //Выводит всех героев и название их команды, у которых тип команды "Герои"
    public void allHeroAndTeam() throws SQLException{
        System.out.println("=== Герои и их команды ===");
        String sql = """
                select h.name, t2.name_team  from hero h
                left join team t2 on t2.hero_id  = h.id\s
                where h.id in (
                	select t.hero_id from team t\s
                	where t.type_team = 'Герои'
                )
                """;
        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.printf("%-20s %-10s", "Имя героя", "Название команды");
            System.out.println();
            while (rs.next()) {
                System.out.printf("%-20s %-10s",
                        rs.getString("name"),
                        rs.getString("name_team"));
                System.out.println();
            }
        }
        System.out.println();
    }

    public void allInformationAboutHero(int heroId) throws SQLException {
        System.out.println("=== Вся информация о герое с выбранным именем ===");
        String sql = """
                select h.name, h.role_hero, h.real_person, sp.name_power, ef.name  from hero h
                left join have_powers hp on hp.hero_id = h.id
                left join super_powers sp on hp.power_id = sp.id
                join fighters f on f.hero_id = h.id\s
                join epic_fight ef on f.fight_id = ef.id\s
                where h.id = ?
                group by h.id, h.name, h.role_hero, h.real_person
                """;
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, heroId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-20s %-10s %-30s %-30s %-40s%n",
                        "Имя героя", "Роль", "Настоящее имя", "Суперсилы", "Битвы");
                while (rs.next()) {
                    System.out.printf("%-20s %-10s %-30s %-30s %-40s%n",
                            rs.getString("name"),
                            rs.getString("role_hero"),
                            rs.getString("real_person"),
                            rs.getString("powers"),
                            rs.getString("fights"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    //Все команды с количеством героев
    public void allTeamWithCountHero() throws SQLException {
        System.out.println("=== Все команды с количеством героев ===");
        String sql = """
                select t.name_team, count(*) as count_hero from team t\s
                group by t.name_team\s
                order by count(*) desc
                """;
        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.printf("%-30s %-10s%n", "Название команды", "Количество героев");
            while (rs.next()) {
                System.out.printf("%-30s %-10d%n", rs.getString("name_team"), rs.getInt("count_hero"));
            }
        }
        System.out.println();
    }

}
