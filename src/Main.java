import java.util.Scanner;
import todo.TaskService;


void main() {
    Scanner scanner = new Scanner(System.in);
    TaskService todoList = new TaskService(scanner);
    todoList.init();
    todoList.fillFromFile();

    int variant = 0;

    while (variant != 7) {
        help();
        try {
            variant = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
            continue;
        }

        switch (variant) {
            case 1 -> {
                todoList.printAllTasks();
            }
            case 2 -> {
                todoList.addTask();
            }
            case 3 -> {
                todoList.editTask();
            }
            case 4 -> {
                todoList.removeTask();
            }
            case 5 -> {
                todoList.completeTask();
            }
            case 6 -> {
                todoList.reopenTask();
            }
            case 7 -> {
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
    System.out.println("4. Удалить задачу");
    System.out.println("5. Выполнить задачу");
    System.out.println("6. Переоткрыть задачу");
    System.out.println("7. Выход");
    System.out.print("Выберите вариант 1 - 7: ");
}
