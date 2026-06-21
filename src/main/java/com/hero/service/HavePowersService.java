package com.hero.service;

import com.hero.dao.HavePowersDao;
import com.hero.model.HavePowers;

import java.sql.SQLException;

public class HavePowersService {
    private final HavePowersDao havePowersDao = new HavePowersDao();

    //create
    public void havePowersCreate(HavePowers havePowers) throws SQLException {
        System.out.println("=== CREATE - Создание связи герой-суперсила ===");
        int id = havePowersDao.insert(havePowers);
        System.out.printf("Создана связка: id = %d, power_id = %d, hero_id = %d, описание: %s%n",
                id, havePowers.getPowerId(), havePowers.getHeroId(), havePowers.getDescriptionOfPower());
    }

    //read
    public void havePowersRead() throws SQLException {
        System.out.println("=== READ - Чтение всех связок герой-суперсила ===");

        System.out.printf("%-5s %-10s %-10s %-40s%n", "ID", "Power ID", "Hero ID", "Описание");
        for (HavePowers hp : havePowersDao.findAll()) {
            System.out.printf("%-5d %-10d %-10d %-40s%n",
                    hp.getId(),
                    hp.getPowerId(),
                    hp.getHeroId(),
                    hp.getDescriptionOfPower());
        }
    }

    //update
    public void havePowersUpdate(int id, String newDescription) throws SQLException {
        System.out.println("=== UPDATE - Изменение описания силы у героя ===");

        havePowersDao.findById(id).ifPresent(hp -> {
            String oldDescription = hp.getDescriptionOfPower();
            hp.setDescriptionOfPower(newDescription);
            try {
                boolean ok = havePowersDao.update(hp);
                System.out.printf("Обновлена связка id = %d: описание '%s' -> '%s' (Успех=%b)%n",
                        id, oldDescription, hp.getDescriptionOfPower(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления связки: " + e.getMessage());
            }
        });
    }

    //delete
    public void havePowersDelete(int id) throws SQLException {
        System.out.println("=== DELETE - Удаление связки ===");
        boolean deleted = havePowersDao.delete(id);
        System.out.printf("Удалена связка id=%d (успех=%b)%n", id, deleted);
    }
}
