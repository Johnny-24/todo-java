import java.util.Scanner;
//import todo.TaskService;
import todo.Task;

void main() {

    Task task1 = new Task("Изучить Java");

    Task task2 = new Task("Изучить Spring", true);

    task1.printInfo();
    task2.printInfo();

    task1.complete();
    task1.changeTitle("Изучить Java Core");

    task1.printInfo();



    /*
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
            System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
            continue;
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
    */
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
