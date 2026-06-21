package com.hero.service;

import com.hero.dao.SuperPowersDao;
import com.hero.model.SuperPowers;

import java.sql.SQLException;

public class SuperPowersService {
    private final SuperPowersDao superPowersDao = new SuperPowersDao();

    //create
    public void superPowerCreate(SuperPowers superPowers) throws SQLException {
        System.out.println("=== CREATE - Создание супер силы ===");
        int superPowersId = superPowersDao.insert(superPowers);
        System.out.printf("Создана супер сила: id = %d, %s%n", superPowersId, superPowers.getNamePower());
    }

    //read
    public void superPowerRead() throws SQLException {
        System.out.println("=== READ - чтение всех супер сил ===");

        System.out.printf("%-10s %-20s", "ID", "Название силы");
        System.out.println();
        for (SuperPowers sp : superPowersDao.findAll()) {
            System.out.printf("%-10s %-20s",
                    sp.getId(),
                    sp.getNamePower());
            System.out.println();
        }
    }

    //update
    public void superPowerUpdate(int spId, String newNameSp) throws SQLException {
        System.out.println("=== UPDATE - Обновление супер силы ===");

        superPowersDao.findById(spId).ifPresent(superPowers -> {
            String oldNamePower = superPowers.getNamePower();
            superPowers.setNamePower(newNameSp);
            try {
                boolean ok = superPowersDao.update(superPowers);
                System.out.printf("Обновлена супер сила id = %d: '%s' -> '%s' (Успех=%b)%n",
                        spId, oldNamePower, superPowers.getNamePower(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления супер силы: " + e.getMessage());
            }
        });
    }

    public void superPowerDelete (int spId) throws SQLException {
        System.out.println("=== DELETE - ===");

        boolean deleted = superPowersDao.delete(spId);
        System.out.printf("Удалена супер сила id=d% (успех=%d)%n", spId, deleted);
    }

}
