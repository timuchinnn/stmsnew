package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    // Указываем путь к локальному файлу базы данных SQLite
    private static final String URL = "jdbc:sqlite:stms.db";

    // Статический блок: выполняется самым первым при запуске программы.
    // Он принудительно ищет и "будит" драйвер SQLite.
    static {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("Драйвер SQLite успешно найден!");
        } catch (ClassNotFoundException e) {
            System.err.println("КРИТИЧЕСКАЯ ОШИБКА: Драйвер SQLite не найден!");
            System.err.println("Убедитесь, что файл sqlite-jdbc.jar добавлен как библиотека.");
            e.printStackTrace();
        }
    }

    // Метод для получения соединения с базой
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Метод для создания таблиц с нуля
    public void initializeDatabase() {
        String createStudentsTable = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL)";

        String createTasksTable = "CREATE TABLE IF NOT EXISTS tasks (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT, " +
                "status TEXT DEFAULT 'TODO', " +
                "student_id INTEGER, " +
                "FOREIGN KEY(student_id) REFERENCES students(id))";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createStudentsTable);
            stmt.execute(createTasksTable);
            System.out.println("База данных успешно инициализирована и готова к работе.");

        } catch (SQLException e) {
            System.out.println("Ошибка при создании таблиц БД: " + e.getMessage());
        }
    }
}