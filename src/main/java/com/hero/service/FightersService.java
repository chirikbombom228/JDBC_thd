package com.hero.service;

import com.hero.dao.FightersDao;
import com.hero.model.Fighters;

import java.sql.SQLException;

public class FightersService {
    private final FightersDao fightersDao = new FightersDao();

    //create
    public void fightersCreate(Fighters fighters) throws SQLException {
        System.out.println("=== CREATE - Создание участника битвы ===");
        int id = fightersDao.insert(fighters);
        System.out.printf("Создана связка: id = %d, hero_id = %d, fight_id = %d%n",
                id, fighters.getHeroId(), fighters.getFightId());
    }

    //read
    public void fightersRead() throws SQLException {
        System.out.println("=== READ - Чтение всех связок герой-битва ===");

        System.out.printf("%-5s %-10s %-10s%n", "ID", "Hero ID", "Fight ID");
        for (Fighters f : fightersDao.findAll()) {
            System.out.printf("%-5d %-10d %-10d%n",
                    f.getId(),
                    f.getHeroId(),
                    f.getFightId());
        }
    }

    //update
    public void fightersUpdate(int fightersId, int newFightId) throws SQLException {
        System.out.println("=== UPDATE - Изменение битвы для участника ===");

        fightersDao.findById(fightersId).ifPresent(fighters -> {
            int oldFightId = fighters.getFightId();
            fighters.setFightId(newFightId);
            try {
                boolean ok = fightersDao.update(fighters);
                System.out.printf("Обновлена связка id = %d: fight_id %d -> %d (Успех=%b)%n",
                        fightersId, oldFightId, fighters.getFightId(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления связки: " + e.getMessage());
            }
        });
    }

    //delete
    public void fightersDelete(int fightersId) throws SQLException {
        System.out.println("=== DELETE - Удаление связки ===");
        boolean deleted = fightersDao.delete(fightersId);
        System.out.printf("Удалена связка id=%d (успех=%b)%n", fightersId, deleted);
    }
}
