import java.util.Scanner;
import java.util.ArrayList;

void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> todoList = new ArrayList<String>();
    System.out.println("Добро пожаловать в список задач!");
    int variant = 0;

    while (variant != 5) {
        help();
        try {
            variant = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести целое число, попробуйте ещё раз.");
        }

        switch (variant) {
            case 1 -> {
                printAllTasks(todoList);
            }
            case 2 -> {
                List<String> newList = createTask(todoList);
                todoList.clear();
                todoList.addAll(newList);
            }
            case 3 -> {
                List<String> newList = editTask(todoList);
                todoList.clear();
                todoList.addAll(newList);
            }
            case 4 -> {
                List<String> newList = removeTask(todoList);
                todoList.clear();
                todoList.addAll(newList);
            }
            case 5 -> {
                System.out.println("Досвидания!");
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
    System.out.println("1. Список задач");
    System.out.println("2. Создать задачу");
    System.out.println("3. Изменить задачу");
    System.out.println("4. удалить задачу");
    System.out.println("5. Выход");
    System.out.print("Выберите вариант 1 - 5: ");
}

/**
 * Выводит весь список задач в консоль.
 *
 * @param arr список задач
 */
void printAllTasks (ArrayList<String> arr) {
    if (arr.isEmpty()) {
        System.out.println("Список пуст");
        System.out.println(" ");
    } else {
        System.out.println(" ");
        System.out.println("Список задач: ");
        int index = 1;
        for (String task : arr) {
            System.out.println(index + " " + task);
            index++;
        }
        System.out.println(" ");
    }
}

/**
 * Создание элемента списка
 *
 * @param arr исходный список задач
 * @return новый список задач с добавленным элементом
 */
List<String> createTask (List<String> arr) {
    Scanner scanner = new Scanner(System.in);
    List<String> copyArray = new ArrayList<>(arr);
    System.out.print("Введите название задачи: ");
    String task = scanner.nextLine();
    copyArray.add(task);
    System.out.println("Задача добавлена");
    System.out.println(" ");
    return copyArray;
}

/**
 * Изменение элемента списка
 *
 * @param arr исходный список задач
 * @return новый список задач с измененным элементом
 */
List<String> editTask (List<String> arr) {
    Scanner scanner = new Scanner(System.in);
    List<String> copyArray = new ArrayList<>(arr);
    System.out.print("Введите номер задачи: ");
    int id = Integer.parseInt(scanner.nextLine()) - 1;
    System.out.print("Введите новое название задачи: ");
    String newTask = scanner.nextLine();
    copyArray.set(id, newTask);
    System.out.println("Задача изменена!");
    System.out.println(" ");
    return copyArray;
}

/**
 * Удаление элемента списка
 *
 * @param arr исходный список задач
 * @return новый список задач с удаленным элементом
 */
List<String> removeTask (List<String> arr) {
    Scanner scanner = new Scanner(System.in);
    List<String> copyArray = new ArrayList<>(arr);
    System.out.print("Введите номер задачи: ");
    int id = Integer.parseInt(scanner.nextLine()) - 1;
    copyArray.remove(id);
    System.out.println("Задача удалена!");
    System.out.println(" ");
    return copyArray;
}
