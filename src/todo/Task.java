package todo;

public class Task {
    private String  title;
    private boolean completed;

    public Task(String title) {
        checkTitle(title);
        this.title = title;
        this.completed = false;
    }

    public Task(String title, boolean completed) {
        checkTitle(title);
        this.title = title;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public void changeTitle(String title) {
        checkTitle(title);
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        completed = true;
    }

    public void reopen() {
        completed = false;
    }

    public void checkTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название задачи не может быть пустым");
        }
    }

    public void printInfo() {
        System.out.print("Задача: " + title + ".");
        System.out.println(" Выполнена: " + (completed ? "Да" : "Нет"));
    }
}