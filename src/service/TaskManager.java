package service;

import db.DatabaseManager;
import model.Task;
import model.TaskStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    public boolean registerStudent(String username, String password) {
        String sql = "INSERT INTO students(username, password) VALUES(?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Ошибка регистрации (возможно, логин занят): " + e.getMessage());
            return false;
        }
    }

    public int loginStudent(String username, String password) {
        String sql = "SELECT id FROM students WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("Ошибка входа: " + e.getMessage());
        }
        return -1;
    }

    public void addTask(String title, String description, int studentId) {
        String sql = "INSERT INTO tasks(title, description, status, student_id) VALUES(?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, description);
            pstmt.setString(3, TaskStatus.TODO.name());
            pstmt.setInt(4, studentId);
            pstmt.executeUpdate();
            System.out.println("Задача успешно добавлена!");
        } catch (SQLException e) {
            System.out.println("Ошибка добавления задачи: " + e.getMessage());
        }
    }

    public List<Task> getTasksByStudent(int studentId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE student_id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                tasks.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        TaskStatus.valueOf(rs.getString("status")),
                        rs.getInt("student_id")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Ошибка получения задач: " + e.getMessage());
        }
        return tasks;
    }

    public void updateTaskStatus(int taskId, TaskStatus newStatus) {
        String sql = "UPDATE tasks SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newStatus.name());
            pstmt.setInt(2, taskId);
            pstmt.executeUpdate();
            System.out.println("Статус задачи обновлен!");
        } catch (SQLException e) {
            System.out.println("Ошибка обновления статуса: " + e.getMessage());
        }
    }
}