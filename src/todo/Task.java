package todo;

public class Task {
    private String  title;
    private boolean completed;

    public Task(String title, boolean completed) {
        this(title);
        this.completed = completed;
    }

    public Task(String title) {
        validateTitle(title);
        this.title = title;
        this.completed = false;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getTitle() {
        return title;
    }

    public void changeTitle(String title) {
        validateTitle(title);
        this.title = title;
    }

    public void complete() {
        completed = true;
    }

    public void reopen() {
        completed = false;
    }
//
//    public void printInfo() {
//        System.out.print("Задача: " + title + ".");
//        System.out.println(" Выполнена: " + (completed ? "Да" : "Нет"));
//    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название задачи не может быть пустым");
        }
    }
}