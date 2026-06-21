package com.hero;

import com.hero.db.ConnectionManager;
import com.hero.service.BusinessQueryServiceHeroTHD;
import com.hero.db.SchemaInitializer;
import com.hero.model.*;
import com.hero.service.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

public class main {

    private static final Scanner scanner = new Scanner(System.in);

    // Сервисы
    private static final HeroService heroService = new HeroService();
    private static final EpicFightService epicFightService = new EpicFightService();
    private static final SuperPowersService superPowersService = new SuperPowersService();
    private static final HeadquartersService headquartersService = new HeadquartersService();
    private static final TeamService teamService = new TeamService();
    private static final FightersService fightersService = new FightersService();
    private static final HavePowersService havePowersService = new HavePowersService();
    private static final BusinessQueryServiceHeroTHD businessService = new BusinessQueryServiceHeroTHD();

    public static void main(String[] args) {
//        try {
//            // 1. Инициализация схемы БД (DDL + DML)
//            SchemaInitializer.initialize();
//            System.out.println("✅ База данных инициализирована!\n");
//        } catch (SQLException e) {
//            System.err.println("❌ Ошибка инициализации БД: " + e.getMessage());
//            return;
//        }

        // 2. Запуск меню
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1 -> handleHeroMenu();
                case 2 -> handleEpicFightMenu();
                case 3 -> handleSuperPowerMenu();
                case 4 -> handleHeadquartersMenu();
                case 5 -> handleTeamMenu();
                case 6 -> handleFightersMenu();
                case 7 -> handleHavePowersMenu();
                case 8 -> handleBusinessQueries();
                case 0 -> {
                    exit = true;
                    System.out.println("Завершение работы.");
                }
                default -> System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }

        // 3. Закрыть пул соединений
        ConnectionManager.close();
    }

    private static void printMainMenu() {
        System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
        System.out.println("1. Работа с Героями");
        System.out.println("2. Работа с Эпическими битвами");
        System.out.println("3. Работа с Супер силами");
        System.out.println("4. Работа с Штаб-квартирами");
        System.out.println("5. Работа с Командами");
        System.out.println("6. Работа с Битвами");
        System.out.println("7. Работа с Имеющими силы");
        System.out.println("8. Бизнес запросы");
        System.out.println("0. Выход");
    }

    // ------------------ HERO ------------------
    private static void handleHeroMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Hero CRUD ---");
            System.out.println("1. Создать героя");
            System.out.println("2. Показать всех героев");
            System.out.println("3. Обновить роль героя");
            System.out.println("4. Удалить героя по id");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> createHero();
                case 2 -> readHeroes();
                case 3 -> updateHero();
                case 4 -> deleteHero();
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void createHero() {
        System.out.println("Введите данные героя:");
        String name = readString("Имя: ");
        String realPerson = readString("Настоящее имя: ");
        String roleHero = readString("Роль (Герой/Злодей): ");
        int enemyId = readInt("ID врага (0 если нет): ");
        int hqId = readInt("ID штаб-квартиры (0 если нет): ");
        Hero hero = new Hero();
        hero.setName(name);
        hero.setRealPerson(realPerson);
        hero.setRoleHero(roleHero);
        hero.setEnemyId(enemyId == 0 ? 0 : enemyId);
        hero.setHeadquarterId(hqId == 0 ? 0 : hqId);
        try {
            heroService.heroCreate(hero);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void readHeroes() {
        try {
            heroService.heroRead();
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void updateHero() {
        int id = readInt("ID героя для обновления: ");
        String newRole = readString("Новая роль: ");
        try {
            heroService.heroUpdate(id, newRole);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void deleteHero() {
        int id = readInt("ID героя для удаления: ");
        try {
            heroService.heroDelete(id);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // ------------------ EPIC FIGHT ------------------
    private static void handleEpicFightMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- EpicFight CRUD ---");
            System.out.println("1. Создать битву");
            System.out.println("2. Показать все битвы");
            System.out.println("3. Обновить название битвы");
            System.out.println("4. Удалить битву");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> createEpicFight();
                case 2 -> readEpicFights();
                case 3 -> updateEpicFight();
                case 4 -> deleteEpicFight();
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    private static void createEpicFight() {
        System.out.println("Введите данные битвы:");
        String name = readString("Название: ");
        LocalDate date = LocalDate.parse(readString("Дата (ГГГГ-ММ-ДД): "));
        String place = readString("Место: ");
        String result = readString("Результат (Победа светлой стороны/Победа сил зла/Ничья): ");
        EpicFight fight = new EpicFight(0, name, date, place, result);
        try {
            epicFightService.epicFightCreate(fight);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void readEpicFights() {
        try {
            epicFightService.epicFightRead();
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void updateEpicFight() {
        int id = readInt("ID битвы: ");
        String newName = readString("Новое название: ");
        try {
            epicFightService.epicFightUpdate(id, newName);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void deleteEpicFight() {
        int id = readInt("ID битвы для удаления: ");
        try {
            epicFightService.epicFightDelete(id);
        } catch (SQLException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Аналогичные методы для других сущностей (SuperPowers, Headquarters, Team, Fighters, HavePowers)
    // Здесь приведу сокращённо, но в твоём проекте реализуй полностью по такому же шаблону.

    // SuperPowers
    private static void handleSuperPowerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- SuperPowers CRUD ---");
            System.out.println("1. Создать силу");
            System.out.println("2. Показать все силы");
            System.out.println("3. Обновить название силы");
            System.out.println("4. Удалить силу");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> {
                    String name = readString("Название силы: ");
                    SuperPowers sp = new SuperPowers(0, name);
                    try { superPowersService.superPowerCreate(sp); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 2 -> { try { superPowersService.superPowerRead(); } catch (SQLException e) { e.printStackTrace(); } }
                case 3 -> {
                    int id = readInt("ID силы: ");
                    String newName = readString("Новое название: ");
                    try { superPowersService.superPowerUpdate(id, newName); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 4 -> {
                    int id = readInt("ID силы для удаления: ");
                    try { superPowersService.superPowerDelete(id); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 0 -> back = true;
            }
        }
    }

    // Headquarters
    private static void handleHeadquartersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Headquarters CRUD ---");
            System.out.println("1. Создать штаб-квартиру");
            System.out.println("2. Показать все штабы");
            System.out.println("3. Обновить адрес штаба");
            System.out.println("4. Удалить штаб");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> {
                    String type = readString("Тип (Герой/Злодей): ");
                    String address = readString("Адрес: ");
                    String secLevel = readString("Уровень безопасности (Низкий/Средний/Высокий): ");
                    Headquarters hq = new Headquarters(0, type, address, secLevel);
                    try { headquartersService.headquartersCreate(hq); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 2 -> { try { headquartersService.headquartersRead(); } catch (SQLException e) { e.printStackTrace(); } }
                case 3 -> {
                    int id = readInt("ID штаба: ");
                    String newAddress = readString("Новый адрес: ");
                    try { headquartersService.headquartersUpdate(id, newAddress); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 4 -> {
                    int id = readInt("ID штаба для удаления: ");
                    try { headquartersService.headquartersDelete(id); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 0 -> back = true;
            }
        }
    }

    // Team
    private static void handleTeamMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Team CRUD ---");
            System.out.println("1. Добавить участника команды");
            System.out.println("2. Показать все команды");
            System.out.println("3. Обновить роль участника");
            System.out.println("4. Удалить запись из команды");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> {
                    String nameTeam = readString("Название команды: ");
                    int heroId = readInt("ID героя: ");
                    String typeTeam = readString("Тип команды (Герои/Злодеи/Нейтралы): ");
                    String role = readString("Роль участника: ");
                    Team t = new Team(0, nameTeam, heroId, typeTeam, role);
                    try { teamService.teamCreate(t); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 2 -> { try { teamService.teamRead(); } catch (SQLException e) { e.printStackTrace(); } }
                case 3 -> {
                    int id = readInt("ID записи: ");
                    String newRole = readString("Новая роль: ");
                    try { teamService.teamUpdate(id, newRole); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 4 -> {
                    int id = readInt("ID записи для удаления: ");
                    try { teamService.teamDelete(id); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 0 -> back = true;
            }
        }
    }

    // Fighters
    private static void handleFightersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Fighters CRUD ---");
            System.out.println("1. Добавить участника битвы");
            System.out.println("2. Показать всех участников");
            System.out.println("3. Изменить битву у участника");
            System.out.println("4. Удалить участника");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> {
                    int heroId = readInt("ID героя: ");
                    int fightId = readInt("ID битвы: ");
                    Fighters f = new Fighters(0, heroId, fightId);
                    try { fightersService.fightersCreate(f); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 2 -> { try { fightersService.fightersRead(); } catch (SQLException e) { e.printStackTrace(); } }
                case 3 -> {
                    int id = readInt("ID записи fighters: ");
                    int newFightId = readInt("Новый ID битвы: ");
                    try { fightersService.fightersUpdate(id, newFightId); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 4 -> {
                    int id = readInt("ID записи для удаления: ");
                    try { fightersService.fightersDelete(id); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 0 -> back = true;
            }
        }
    }

    // HavePowers
    private static void handleHavePowersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- HavePowers CRUD ---");
            System.out.println("1. Назначить силу герою");
            System.out.println("2. Показать все связи");
            System.out.println("3. Обновить описание силы");
            System.out.println("4. Удалить связь");
            System.out.println("0. Назад");
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> {
                    int powerId = readInt("ID суперсилы: ");
                    int heroId = readInt("ID героя: ");
                    String desc = readString("Описание: ");
                    HavePowers hp = new HavePowers(0, powerId, heroId, desc);
                    try { havePowersService.havePowersCreate(hp); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 2 -> { try { havePowersService.havePowersRead(); } catch (SQLException e) { e.printStackTrace(); } }
                case 3 -> {
                    int id = readInt("ID записи: ");
                    String newDesc = readString("Новое описание: ");
                    try { havePowersService.havePowersUpdate(id, newDesc); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 4 -> {
                    int id = readInt("ID записи для удаления: ");
                    try { havePowersService.havePowersDelete(id); } catch (SQLException e) { e.printStackTrace(); }
                }
                case 0 -> back = true;
            }
        }
    }

    private static void handleBusinessQueries() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== БИЗНЕС ЗАПРОСЫ ==========");
            System.out.println("1. Топ-3 героя по количеству битв");
            System.out.println("2. Все герои и название их команды");
            System.out.println("3. (Запрос 3)");
            System.out.println("4. (Запрос 4)");
            System.out.println("5. (Запрос 5)");
            System.out.println("0. Назад");
            int choice = readInt("Выберите запрос: ");
            switch (choice) {
                case 1 -> {
                    try {
                        businessService.top3HeroByBattles();
                    } catch (SQLException e) {
                        System.err.println("Ошибка выполнения запроса: " + e.getMessage());
                    }
                }
                case 2 -> {
                    try {
                        businessService.allHeroAndTeam();
                    } catch (SQLException e) {
                        System.err.println("Ошибка выполнения запроса: " + e.getMessage());
                    }
                }
                case 3 -> {
                    try {
                        Scanner sc = new Scanner(System.in);
                        System.out.print("Введите айди героя, информацию о котором хотите узнать: ");
                        int id = sc.nextInt();
                        businessService.allInformationAboutHero(id);
                    } catch (SQLException e) {
                        System.err.println("Ошибка выполнения запроса: " + e.getMessage());
                    }
                }
                case 4 -> {
                    try {
                        businessService.allTeamWithCountHero();
                    } catch (SQLException e) {
                        System.err.println("Ошибка выполнения запроса: " + e.getMessage());
                    }
                }
                case 5 -> System.out.println("Запрос 5 будет реализован позже.");
                case 0 -> back = true;
                default -> System.out.println("Неверный ввод.");
            }
        }
    }

    // Вспомогательные методы для ввода
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Введите число.");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        return val;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
