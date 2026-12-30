package todo;

public class Task {
    private String  title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public Task(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public void changeTitle(String title) {
        this.title = title;
    }

    public void complete() {
        completed = true;
    }

    public void printInfo() {
        System.out.print("Задача: " + title + ".");
        System.out.println(" Выполнена: " + (completed ? "Да" : "Нет"));
    }
}