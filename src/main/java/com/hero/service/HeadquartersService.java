package com.hero.service;

import com.hero.dao.HeadquartersDao;
import com.hero.model.Headquarters;

import java.sql.SQLException;

public class HeadquartersService {
    private final HeadquartersDao headquartersDao = new HeadquartersDao();

    //create
    public void headquartersCreate(Headquarters headquarters) throws SQLException {
        System.out.println("=== CREATE - Создание штаб-квартиры ===");
        int hqId = headquartersDao.insert(headquarters);
        System.out.printf("Создана штаб-квартира: id = %d, адрес: %s%n", hqId, headquarters.getAddress());
    }

    //read
    public void headquartersRead() throws SQLException {
        System.out.println("=== READ - чтение всех штаб-квартир ===");

        System.out.printf("%-5s %-15s %-40s %-20s%n", "ID", "Тип", "Адрес", "Уровень безопасности");
        for (Headquarters hq : headquartersDao.findAll()) {
            System.out.printf("%-5d %-15s %-40s %-20s%n",
                    hq.getId(),
                    hq.getTypeHq(),
                    hq.getAddress(),
                    hq.getSecurityLevel());
        }
    }

    //update
    public void headquartersUpdate(int hqId, String newAdress) throws SQLException {
        System.out.println("=== UPDATE - Обновление штаб-квартиры ===");

        headquartersDao.findById(hqId).ifPresent(hq -> {
            String oldAdress = hq.getAddress();
            hq.setAddress(newAdress);
            try {
                boolean ok = headquartersDao.update(hq);
                System.out.printf("Обновлена штаб-квартира id = %d: адрес '%s' -> '%s' (Успех=%b)%n",
                        hqId, oldAdress, hq.getAddress(), ok);
            } catch (SQLException e) {
                System.out.println("Ошибка обновления штаб-квартиры: " + e.getMessage());
            }
        });
    }

    //delete
    public void headquartersDelete(int hqId) throws SQLException {
        System.out.println("=== DELETE - Удаление штаб-квартиры ===");

        boolean deleted = headquartersDao.delete(hqId);
        System.out.printf("Удалена штаб-квартира id=%d (успех=%b)%n", hqId, deleted);
    }
}
