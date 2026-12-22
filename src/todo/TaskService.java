package todo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskService {
    private List<String> list;
    private final Scanner scanner;

    public TaskService(Scanner scanner) {
        this.scanner = scanner;
        this.list = new ArrayList<>();
    }

    public void init() {
        list.clear();
        System.out.println("Добро пожаловать в список задач!");
    }

    // Выводит весь список задач в консоль.
    public void printAllTasks () {
        if (list.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println(" ");
        } else {
            System.out.println(" ");
            System.out.println("Список задач: ");
            int index = 1;
            for (String task : list) {
                System.out.println(index + " " + task);
                index++;
            }
            System.out.println(" ");
        }
    }

    // Создание элемента списка
    public void createTask () {
        System.out.print("Введите название задачи: ");
        String task = scanner.nextLine();
        list.add(task);
        System.out.println("Задача добавлена");
        System.out.println(" ");
    }

    // Изменение элемента списка
    public void editTask () {
        System.out.print("Введите номер задачи: ");
        int id = Integer.parseInt(scanner.nextLine()) - 1;
        System.out.print("Введите новое название задачи: ");
        String newTask = scanner.nextLine();
        list.set(id, newTask);
        System.out.println("Задача изменена!");
        System.out.println(" ");
    }

    // Удаление элемента списка
    public void removeTask () {
        System.out.print("Введите номер задачи: ");
        int id = Integer.parseInt(scanner.nextLine()) - 1;
        list.remove(id);
        System.out.println("Задача удалена!");
        System.out.println(" ");
    }
}