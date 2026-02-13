package model;

public class Task {
    private int id;
    private String title;
    private String description;
    private TaskStatus status;
    private int studentId;

    public Task(int id, String title, String description, TaskStatus status, int studentId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.studentId = studentId;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public int getStudentId() { return studentId; }

    @Override
    public String toString() {
        return "ID: " + id + " | Статус: [" + status + "] | " + title + " (" + description + ")";
    }
}