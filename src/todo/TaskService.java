package todo;

import todo.Task;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final Scanner scanner;
    private static final String FILE_NAME = "todoListData.txt";

    public TaskService(Scanner scanner) {
        this.scanner = scanner;
    }

    public void init() {
        System.out.println("Добро пожаловать в список задач!");
    }

    // Выводит весь список задач в консоль.
    public void getTasks () {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        System.out.println();
        System.out.println("Список задач: ");
        int index = 1;
        List<Task> copyOfTasks = List.copyOf(tasks);
        for (Task task : copyOfTasks) {
            String taskStatus = task.isCompleted() ? "[x] " : "[ ] ";
            System.out.println(index + ". " + taskStatus + task.getTitle());
            index++;
        }
        System.out.println();
    }

    // Создание элемента списка
    public void addTask () {
        String taskTitle  = "";
        while (taskTitle.isBlank()) {
            System.out.print("Введите название задачи: ");
            taskTitle = scanner.nextLine();
            if (taskTitle == null || taskTitle.isBlank()) {
                System.out.println("Название задачи не может быть пустым");
                continue;
            }
            Task task = new Task(taskTitle);
            tasks.add(task);
            System.out.println("Задача добавлена");
            System.out.println();
        }
    }

    // Изменение элемента списка
    public void editTask () {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        int variant = -1;
        while (variant < 0) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            } else if (variant < 0 || variant > tasks.size()) {
                System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                continue;
            }

            String newTitle = "";
            int index = variant - 1;
            while (newTitle.trim().isEmpty()) {
                System.out.print("Введите новое название задачи: ");
                newTitle = scanner.nextLine();
                if (newTitle.trim().isEmpty()) {
                    System.out.println("Задача не может быть пустой, введите ее еще раз:");
                } else {
                    Task task = tasks.get(index);
                    task.changeTitle(newTitle);
                    System.out.println("Задача изменена!");
                    System.out.println();
                }
            }
        }
    }

    // Удаление элемента списка
    public void removeTask () {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }
        int variant = -1;
        while (!tasks.isEmpty()) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            } else if (variant < 0 || variant > tasks.size()) {
                System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                continue;
            }

            int index = variant - 1;
            tasks.remove(index);
            System.out.println("Задача удалена!");
            System.out.println();
            break;
        }
    }

    // Отметить задачу как выполененная
    public void completeTask() {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        int variant = -1;
        while (variant < 0) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            } else if (variant < 0 || variant > tasks.size()) {
                System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                continue;
            }
            int index = variant - 1;
            Task task = tasks.get(index);
            task.complete();
            System.out.println("Задача выполнена!");
            System.out.println();
        }
    }

    // Отметить задачу как невыполененная
    public void reopenTask() {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return;
        }

        int variant = -1;
        while (variant < 0) {
            System.out.print("Введите номер задачи или '0' для отмены: ");
            try {
                variant = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
                continue;
            }

            if (variant == 0) {
                return;
            } else if (variant < 0 || variant > tasks.size()) {
                System.out.println("Такой задаычи не существует, попробуйте введите другой номер");
                continue;
            }
            int index = variant - 1;
            Task task = tasks.get(index);
            task.reopen();
            System.out.println("Задача переоткрыта!");
            System.out.println();
        }
    }

    // Заполнение сиска из файла
    public void fillFromFile () {
        Path path = Path.of(FILE_NAME);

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
                        String[] arrayFromLine = line.split("\\|");
                        boolean completed = Boolean.parseBoolean(arrayFromLine[0]);
                        String title = arrayFromLine[1];
                        Task task = new Task(title, completed);
                        tasks.add(task);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }

    // Запись в файл
    public void writeInFile () {
        try (PrintWriter file = new PrintWriter(FILE_NAME, StandardCharsets.UTF_8)) {
            if (!tasks.isEmpty()) {
                for (Task task : tasks) {
                    file.println(task.isCompleted() + "|" + task.getTitle());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());
        }
    }
}