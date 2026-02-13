import db.DatabaseManager;
import model.Task;
import model.TaskStatus;
import service.TaskManager;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseManager dbManager = new DatabaseManager();
        dbManager.initializeDatabase();

        TaskManager taskManager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        int loggedInStudentId = -1;

        System.out.println("=== Student Task Management System ===");

        while (true) {
            if (loggedInStudentId == -1) {
                System.out.println("\n--- ВХОД В СИСТЕМУ ---");
                System.out.println("1. Регистрация");
                System.out.println("2. Войти");
                System.out.println("0. Выход");
                System.out.print("> ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    System.out.print("Придумайте логин: ");
                    String username = scanner.nextLine();
                    System.out.print("Придумайте пароль: ");
                    String password = scanner.nextLine();

                    if (taskManager.registerStudent(username, password)) {
                        System.out.println("Успешно! Теперь войдите (Пункт 2).");
                    }
                } else if (choice == 2) {
                    System.out.print("Логин: ");
                    String username = scanner.nextLine();
                    System.out.print("Пароль: ");
                    String password = scanner.nextLine();

                    loggedInStudentId = taskManager.loginStudent(username, password);

                    if (loggedInStudentId != -1) {
                        System.out.println("Добро пожаловать, " + username + "!");
                    } else {
                        System.out.println("Неверный логин или пароль.");
                    }
                } else if (choice == 0) {
                    System.out.println("До свидания!");
                    return;
                } else {
                    System.out.println("Неизвестная команда.");
                }
            } else {
                System.out.println("\n--- ВАШИ ЗАДАЧИ ---");
                System.out.println("1. Добавить задачу");
                System.out.println("2. Мои задачи");
                System.out.println("3. Обновить статус задачи");
                System.out.println("4. Выйти из аккаунта");
                System.out.print("> ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    System.out.print("Название: ");
                    String title = scanner.nextLine();
                    System.out.print("Описание: ");
                    String desc = scanner.nextLine();
                    taskManager.addTask(title, desc, loggedInStudentId);
                } else if (choice == 2) {
                    List<Task> tasks = taskManager.getTasksByStudent(loggedInStudentId);
                    if (tasks.isEmpty()) {
                        System.out.println("У вас пока нет задач.");
                    } else {
                        System.out.println("\nСписок задач:");
                        for (Task t : tasks) {
                            System.out.println(t.toString());
                        }
                    }
                } else if (choice == 3) {
                    System.out.print("ID задачи: ");
                    int taskId = scanner.nextInt();
                    System.out.println("Новый статус: 1. TODO, 2. IN_PROGRESS, 3. DONE");
                    int statusChoice = scanner.nextInt();

                    TaskStatus newStatus = TaskStatus.TODO;
                    if (statusChoice == 2) newStatus = TaskStatus.IN_PROGRESS;
                    if (statusChoice == 3) newStatus = TaskStatus.DONE;

                    taskManager.updateTaskStatus(taskId, newStatus);
                } else if (choice == 4) {
                    loggedInStudentId = -1;
                    System.out.println("Вы вышли из системы.");
                } else {
                    System.out.println("Неизвестная команда.");
                }
            }
        }
    }
}