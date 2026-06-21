package com.hero.service;

import com.hero.dao.EpicFightDao;
import com.hero.model.EpicFight;
import com.hero.model.SuperPowers;

import java.sql.SQLException;

public class EpicFightService {

    private final EpicFightDao epicFightDao = new EpicFightDao();

    //create
    public void epicFightCreate(EpicFight epicFight) throws SQLException {
        System.out.println("=== CREATE - Создание эпической битвы ===");
        int epicFightId = epicFightDao.insert(epicFight);
        System.out.printf("Создана супер сила: id = %d, %s%n ", epicFightId, epicFight.getName());
    }

    //read
    public void epicFightRead() throws SQLException {
        System.out.println("=== READ - чтение эпических битв ===");

        System.out.printf("%-10s %-20s, %-20s, %-30s, %-30s", "ID", "Название битвы", "Дата битвы", "Место", "Результат");
        System.out.println();
        for (EpicFight ef : epicFightDao.findAll()) {
            System.out.printf("%-10s %-20s, %-20s, %-30s, %-30s",
                    ef.getId(),
                    ef.getName(),
                    ef.getDateFight(),
                    ef.getPlace(),
                    ef.getResultFight());
            System.out.println();
        }
    }

    //update(обновление имени)
    public void epicFightUpdate(int epId, String newNameEp) throws SQLException {
        System.out.println("=== UPDATE - Обновление супер силы ===");

        epicFightDao.findById(epId).ifPresent(epicFight -> {
            String oldNameFight = epicFight.getName();
            epicFight.setName(newNameEp);
            try {
                boolean ok = epicFightDao.update(epicFight);
                System.out.printf("Обновлена супер сила id = %d: '%s' -> '%s' (Успех=%b)%n",
                        epId, oldNameFight, epicFight.getName(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления супер силы: " + e.getMessage());
            }
        });
    }

    public void epicFightDelete (int epId) throws SQLException {
        System.out.println("=== DELETE - удаление эпической битвы ===");

        boolean deleted = epicFightDao.delete(epId);
        System.out.printf("Удалена эпическая битва id=d% (успех=%d)%n", epId, deleted);
    }
}
