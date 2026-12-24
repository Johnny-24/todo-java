package todo;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskService {
    private List<String> list;
    private final Scanner scanner;
    private final String fileName = "todoListData.txt";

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

    // Заполнение сиска из файла
    public void fillFromFile () {
        Path path = Path.of(fileName);

        try {
            if (Files.notExists(path)) {
                Files.createFile(path);
                System.out.println("Создан файл: " + path.toAbsolutePath());
                return;
            }

            try (Scanner file = new Scanner(path, StandardCharsets.UTF_8)) {
                while (file.hasNextLine()) {
                    String line = file.nextLine();
                    if (!line.isBlank()) {
                        list.add(line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }

    // Запись в файл
    public void writeInFile () {
        try (PrintWriter file = new PrintWriter(fileName, StandardCharsets.UTF_8)) {
            if (!list.isEmpty()) {
                for (String task : list) {
                    file.println(task);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}