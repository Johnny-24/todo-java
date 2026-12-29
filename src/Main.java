import java.util.Scanner;
import todo.TaskService;

void main() {
    Scanner scanner = new Scanner(System.in);

    TaskService todoList = new TaskService(scanner);
    todoList.init();
    todoList.fillFromFile();

    int variant = 0;

    while (variant != 5) {
        help();
        try {
            variant = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            variant = 0;
            System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
        }

        switch (variant) {
            case 1 -> {
                todoList.printAllTasks();
            }
            case 2 -> {
                todoList.createTask();
            }
            case 3 -> {
                todoList.editTask();
            }
            case 4 -> {
                todoList.removeTask();
            }
            case 5 -> {
                todoList.writeInFile();
                System.out.println("До свидания!");
            }
            default -> {
                System.out.println("Неверный номер!");
            }
        }
    }
}

/**
 * Выводит весь список команд.
 */
void help () {
    System.out.println("1. Просмотреть весь список задач");
    System.out.println("2. Создать новую задачу");
    System.out.println("3. Изменить задачу");
    System.out.println("4. удалить задачу");
    System.out.println("5. Выход");
    System.out.print("Выберите вариант 1 - 5: ");
}
