package com.hero.service;

import com.hero.dao.TeamDao;
import com.hero.model.Team;

import java.sql.SQLException;

public class TeamService {
    private final TeamDao teamDao = new TeamDao();

    //create
    public void teamCreate(Team team) throws SQLException {
        System.out.println("=== CREATE - Создание записи о команде ===");
        int id = teamDao.insert(team);
        System.out.printf("Создана запись: id = %d, команда: %s, герой id = %d%n",
                id, team.getNameTeam(), team.getHeroId());
    }

    //read
    public void teamRead() throws SQLException {
        System.out.println("=== READ - Чтение всех команд ===");

        System.out.printf("%-5s %-25s %-10s %-15s %-20s%n",
                "ID", "Название команды", "Hero ID", "Тип команды", "Роль участника");
        for (Team t : teamDao.findAll()) {
            System.out.printf("%-5d %-25s %-10d %-15s %-20s%n",
                    t.getId(),
                    t.getNameTeam(),
                    t.getHeroId(),
                    t.getTypeTeam(),
                    t.getRoleMember());
        }
    }

    //update
    public void teamUpdate(int teamId, String newRole) throws SQLException {
        System.out.println("=== UPDATE - Изменение роли участника команды ===");

        teamDao.findById(teamId).ifPresent(team -> {
            String oldRole = team.getRoleMember();
            team.setRoleMember(newRole);
            try {
                boolean ok = teamDao.update(team);
                System.out.printf("Обновлена запись id = %d: роль '%s' -> '%s' (Успех=%b)%n",
                        teamId, oldRole, team.getRoleMember(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления команды: " + e.getMessage());
            }
        });
    }

    //delete
    public void teamDelete(int teamId) throws SQLException {
        System.out.println("=== DELETE - Удаление записи о команде ===");
        boolean deleted = teamDao.delete(teamId);
        System.out.printf("Удалена запись id=%d (успех=%b)%n", teamId, deleted);
    }
}
