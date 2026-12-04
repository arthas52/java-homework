package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

class TaskBoard {
    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public void addTask(Priority priority, String task) {
        board.computeIfAbsent(priority, p -> new ArrayList<>()).add(task);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public EnumMap<Priority, ArrayList<String>> getBoard() {
        return board;
    }

    public int getTotalCount() {
        int total = 0;
        for (Priority p : Priority.values()) {
            total += getTasksCount(p);
        }
        return total;
    }
}

public class Task1TaskPriorityBoard {

    private static String tag(Priority p) {
        return String.format("%-10s", "[" + p + "]");
    }

    private static void printBoard(EnumMap<Priority, ArrayList<String>> board) {
        for (Map.Entry<Priority, ArrayList<String>> e : board.entrySet()) {
            System.out.println("  " + tag(e.getKey()) + " (" + e.getValue().size() + " шт.): " + e.getValue());
        }
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removed++;
                    System.out.println("  🗑️ " + tag(entry.getKey()) + " Видалено через Iterator.remove(): " + task);
                }
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        TaskBoard tb = new TaskBoard();
        tb.addTask(Priority.LOW, "Оновити README проєкту");
        tb.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        tb.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        tb.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        tb.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        tb.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        tb.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        tb.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        EnumMap<Priority, ArrayList<String>> board = tb.getBoard();

        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");
        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        printBoard(board);
        System.out.println("  Загальна кількість задач на дошці: " + tb.getTotalCount());

        System.out.println();
        System.out.println("[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  ❌ Спроба виконати board.put(null, ...):");
        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println();
        System.out.println("[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = removeCompletedTasks(board);
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println();
        System.out.println("[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        printBoard(board);
        System.out.println("  Залишилося активних задач: " + tb.getTotalCount());
        System.out.println("===============================================================================");
    }
}