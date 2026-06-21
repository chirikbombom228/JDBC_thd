package com.hero.service;

import com.hero.dao.HeroDao;
import com.hero.model.Hero;

import java.sql.SQLException;

public class HeroService {
    private final HeroDao heroDao = new HeroDao();

    //create
    public void heroCreate(Hero hero) throws SQLException {
        System.out.println("=== CREATE - Создание героя ===");
        int heroId = heroDao.insert(hero);
        System.out.printf("Создан герой: id = %d, имя: %s%n", heroId, hero.getName());
    }

    //read
    public void heroRead() throws SQLException {
        System.out.println("=== READ - Чтение всех героев ===");

        System.out.printf("%-5s %-10s %-10s %-20s %-30s %-20s%n",
                "ID", "Enemy ID", "HQ ID", "Имя", "Настоящее имя", "Роль");
        for (Hero h : heroDao.findAll()) {
            System.out.printf("%-5d %-10d %-10d %-20s %-30s %-20s%n",
                    h.getId(),
                    h.getEnemyId(),
                    h.getHeadquarterId(),
                    h.getName(),
                    h.getRealPerson(),
                    h.getRoleHero());
        }
    }

    //update
    public void heroUpdate(int heroId, String newRole) throws SQLException {
        System.out.println("=== UPDATE - Обновление героя ===");

        heroDao.findById(heroId).ifPresent(hero -> {
            String oldRole = hero.getRoleHero();
            hero.setRoleHero(newRole);
            try {
                boolean ok = heroDao.update(hero);
                System.out.printf("Обновлён герой id = %d: роль '%s' -> '%s' (Успех=%b)%n",
                        heroId, oldRole, hero.getRoleHero(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления героя: " + e.getMessage());
            }
        });
    }

    //delete
    public void heroDelete(int heroId) throws SQLException {
        System.out.println("=== DELETE - Удаление героя ===");
        boolean deleted = heroDao.delete(heroId);
        System.out.printf("Удалён герой id=%d (успех=%b)%n", heroId, deleted);
    }
}
