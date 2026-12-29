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
        System.out.println("Добро пожаловать в список задач!");
    }

    // Выводит весь список задач в консоль.
    public void printAllTasks () {
        if (list.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        System.out.println();
        System.out.println("Список задач: ");
        int index = 1;
        for (String task : list) {
            System.out.println(index + " " + task);
            index++;
        }
        System.out.println();

    }

    // Создание элемента списка
    public void createTask () {
        String task = "";
        while (task.trim().isEmpty()) {
            System.out.print("Введите название задачи: ");
            task = scanner.nextLine();
            if (task.trim().isEmpty()) {
                System.out.println("Задача не может быть пустой, введите ее еще раз:");
            } else {
                list.add(task);
                System.out.println("Задача добавлена");
                System.out.println();
            }
        }
    }

    // Изменение элемента списка
    public void editTask () {
        if (list.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        int variant = -1;
        while (variant <= 0 || variant > list.size()) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            }

            if (variant != 0) {
                String newTask = "";
                while (newTask.trim().isEmpty()) {
                    int index = variant - 1;
                    if (list.size() < variant || variant < 0) {
                        System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                    } else {
                        System.out.print("Введите новое название задачи: ");
                        newTask = scanner.nextLine();
                        if (newTask.trim().isEmpty()) {
                            System.out.println("Задача не может быть пустой, введите ее еще раз:");
                        } else {
                            list.set(index, newTask);
                            System.out.println("Задача изменена!");
                            System.out.println();
                        }
                    }
                }
            }
        }
    }

    // Удаление элемента списка
    public void removeTask () {
        if (list.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }
        int variant = -1;
        while (!list.isEmpty() && (variant <= 0 || variant > list.size())) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            }

            if (variant != 0) {
                int index = variant - 1;
                if (list.size() < variant || variant < 0) {
                    System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                } else {
                    list.remove(index);
                    variant--;
                    System.out.println("Задача удалена!");
                    System.out.println();
                }
            }
        }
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