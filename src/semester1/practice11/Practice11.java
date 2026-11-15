package semester1.practice11;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;
import java.util.Vector;

public class Practice11 {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            choice = readInt("\nВведіть номер завдання (1-40) або 0 для виходу: ");
            System.out.println();
            switch (choice) {
                case 0 -> System.out.println("Роботу завершено.");
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                case 4 -> task4();
                case 5 -> task5();
                case 6 -> task6();
                case 7 -> task7();
                case 8 -> task8();
                case 9 -> task9();
                case 10 -> task10();
                case 11 -> task11();
                case 12 -> task12();
                case 13 -> task13();
                case 14 -> task14();
                case 15 -> task15();
                case 16 -> task16();
                case 17 -> task17();
                case 18 -> task18();
                case 19 -> task19();
                case 20 -> task20();
                case 21 -> task21();
                case 22 -> task22();
                case 23 -> task23();
                case 24 -> task24();
                case 25 -> task25();
                case 26 -> task26();
                case 27 -> task27();
                case 28 -> task28();
                case 29 -> task29();
                case 30 -> task30();
                case 31 -> task31();
                case 32 -> task32();
                case 33 -> task33();
                case 34 -> task34();
                case 35 -> task35();
                case 36 -> task36();
                case 37 -> task37();
                case 38 -> task38();
                case 39 -> task39();
                case 40 -> task40();
                default -> System.out.println("Такого завдання немає.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число!");
            }
        }
    }

    // ===== Блок 1: Типи-обгортки =====

    // Завдання 1
    public static void demonstrateWrapperTwins() {
        Object[] twins = {
                Byte.valueOf((byte) 10), Short.valueOf((short) 500), Integer.valueOf(42), Long.valueOf(100L),
                Float.valueOf(3.14f), Double.valueOf(2.718), Character.valueOf('A'), Boolean.valueOf(true)
        };
        for (Object twin : twins) {
            System.out.println(twin.getClass().getSimpleName() + " = " + twin);
        }
        // ArrayList<int> numbers = new ArrayList<int>(); // помилка компіляції: колекції не можуть зберігати примітиви
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(7);
        numbers.add(14);
        System.out.println("ArrayList<Integer> зберігає числа як об'єкти: " + numbers);
    }

    private static void task1() {
        demonstrateWrapperTwins();
    }

    // Завдання 2
    public static void showCompilerUnderTheHood() {
        ArrayList<Integer> list = new ArrayList<>();
        // Синтаксичний цукор
        int a = 42;
        Integer boxed = a;
        list.add(100);
        int unboxed = list.get(0);
        System.out.println("Цукор:   boxed=" + boxed + ", unboxed=" + unboxed);
        // Те, що бачить компілятор
        Integer boxed2 = Integer.valueOf(a);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(Integer.valueOf(100));
        int unboxed2 = list2.get(0).intValue();
        System.out.println("Компілятор: boxed=" + boxed2 + ", unboxed=" + unboxed2);
        Double d = Double.valueOf(3.14);
        double dp = d.doubleValue();
        Boolean b = Boolean.valueOf(true);
        boolean bp = b.booleanValue();
        System.out.println("Double: " + d + " -> " + dp + ", Boolean: " + b + " -> " + bp);
    }

    private static void task2() {
        showCompilerUnderTheHood();
    }

    // Завдання 3
    public static List<Integer> parseNumbersFromStrings(String[] inputs) {
        List<Integer> result = new ArrayList<>();
        int sum = 0;
        for (String input : inputs) {
            try {
                sum += Integer.parseInt(input);
                result.add(Integer.valueOf(input));
            } catch (NumberFormatException e) {
                System.out.println("  Попередження: '" + input + "' не є числом");
            }
        }
        System.out.println("  Сума (parseInt, примітив int): " + sum);
        return result;
    }

    private static void task3() {
        List<Integer> parsed = parseNumbersFromStrings(new String[]{"120", "-45", "300", "abc", "1024", ""});
        System.out.println("Список Integer (valueOf): " + parsed);
    }

    // Завдання 4
    public static void findMinAndMax(List<Integer> numbers) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int n : numbers) {
            if (n < min) {
                min = n;
            }
            if (n > max) {
                max = n;
            }
        }
        System.out.println("Мінімум: " + min + ", максимум: " + max);
    }

    private static void task4() {
        System.out.println("Integer: " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
        System.out.println("Byte: " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("Short: " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
        System.out.println("Long: " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
        findMinAndMax(Arrays.asList(45, -12, 980, 3, -77, 512));
        int overflow = Integer.MAX_VALUE + 1;
        System.out.println("Integer.MAX_VALUE + 1 = " + overflow + " (== MIN_VALUE: " + (overflow == Integer.MIN_VALUE) + ")");
        int current = Integer.MAX_VALUE - 5;
        int add = 10;
        if (current > Integer.MAX_VALUE - add) {
            System.out.println("Додавання " + add + " до " + current + " спричинить переповнення, пропущено");
        }
    }

    // Завдання 5
    public static void testIntegerPool() {
        Integer a = 100;
        Integer b = 100;
        Integer x = 250;
        Integer y = 250;
        System.out.println("100: a == b -> " + (a == b) + ", a.equals(b) -> " + a.equals(b));
        System.out.println("250: x == y -> " + (x == y) + ", x.equals(y) -> " + x.equals(y));
        System.out.println("Значення 100 лежить у IntegerCache [-128; 127] (один спільний об'єкт), а 250 створює два окремі "
                + "об'єкти в Heap, тому == порівнює різні адреси і дає false.");
    }

    private static void task5() {
        testIntegerPool();
    }

    // Завдання 6
    public static int sumIgnoringNulls(List<Integer> list) {
        int sum = 0;
        for (Integer element : list) {
            if (element != null) {
                sum += element;
            }
        }
        return sum;
    }

    private static void task6() {
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(22);
        temperatures.add(null);
        temperatures.add(15);
        temperatures.add(null);
        temperatures.add(20);
        try {
            int t = temperatures.get(2);
            System.out.println(t);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: розпакування null (під капотом null.intValue())");
        }
        System.out.println("Сума без null: " + sumIgnoringNulls(temperatures));
    }

    // Завдання 7
    public static List<Integer> extractDigitsFromText(String text) {
        List<Integer> digits = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                digits.add(Character.getNumericValue(ch));
            }
        }
        return digits;
    }

    private static void task7() {
        System.out.println("Цифри в тексті: " + extractDigitsFromText("Server-04: CPU 85%, RAM 16GB"));
        double parsed = Double.parseDouble("36.6");
        Double boxed = Double.valueOf("99.95");
        System.out.println("parseDouble: " + parsed + ", valueOf: " + boxed);
        double nan = 0.0 / 0.0;
        double infinity = 1.0 / 0.0;
        System.out.println("isNaN(0.0/0.0): " + Double.isNaN(nan) + ", isInfinite(1.0/0.0): " + Double.isInfinite(infinity));
    }

    // Завдання 8
    public static void convertNumberSystems(int number) {
        System.out.println(number + " у двійковій: " + Integer.toBinaryString(number));
        System.out.println(number + " у вісімковій: " + Integer.toOctalString(number));
        System.out.println(number + " у шістнадцятковій: " + Integer.toHexString(number));
    }

    private static void task8() {
        convertNumberSystems(42);
        System.out.println("parseInt(\"101010\", 2) = " + Integer.parseInt("101010", 2));
        System.out.println("parseInt(\"FF\", 16) = " + Integer.parseInt("FF", 16));
    }

    // ===== Блок 2: ArrayList =====

    private static void task9() {
        String[] fixedArray = new String[3];
        fixedArray[0] = "Київ";
        fixedArray[1] = "Львів";
        fixedArray[2] = "Одеса";
        try {
            fixedArray[3] = "Харків";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Масив фіксованого розміру: ArrayIndexOutOfBoundsException при додаванні 4-го елемента");
        }
        ArrayList<String> dynamicList = new ArrayList<>(Arrays.asList("Київ", "Львів", "Одеса"));
        dynamicList.add("Харків");
        dynamicList.add("Дніпро");
        dynamicList.add(1, "Вінниця");
        dynamicList.remove(0);
        System.out.println("Масив: " + Arrays.toString(fixedArray));
        System.out.println("ArrayList: " + dynamicList);
    }

    // Завдання 10
    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        List<Integer> capacities = new ArrayList<>();
        int capacity = 10;
        capacities.add(capacity);
        for (int size = 1; size <= elementsCount; size++) {
            if (size > capacity) {
                int newCapacity = capacity + (capacity >> 1);
                System.out.println("  Додавання елемента №" + size + ": розширення " + capacity + " -> " + newCapacity);
                capacity = newCapacity;
                capacities.add(capacity);
            }
        }
        return capacities;
    }

    private static void task10() {
        System.out.println("Ланцюжок ємностей: " + traceArrayListCapacity(100));
    }

    // Завдання 11
    public static Object[] growArrayManually(Object[] oldData) {
        int newLength = oldData.length + (oldData.length >> 1);
        Object[] newData = new Object[newLength];
        System.arraycopy(oldData, 0, newData, 0, oldData.length);
        newData[oldData.length] = oldData.length + 1;
        return newData;
    }

    private static void task11() {
        Object[] oldData = new Object[10];
        for (int i = 0; i < oldData.length; i++) {
            oldData[i] = i + 1;
        }
        Object[] newData = growArrayManually(oldData);
        System.out.println("Старий масив: " + Arrays.toString(oldData));
        System.out.println("Новий масив:  " + Arrays.toString(newData));
        // Вставка на індекс 2: усі елементи від 2 до 10 зсуваються на одну позицію вправо
        System.arraycopy(newData, 2, newData, 3, 9);
        newData[2] = 99;
        System.out.println("Після вставки 99 на індекс 2: " + Arrays.toString(newData));
    }

    private static void task12() {
        ArrayList<String> pipeline = new ArrayList<>();
        pipeline.add("Compile");
        pipeline.add("Package");
        pipeline.add("Deploy");
        System.out.println(pipeline + " size=" + pipeline.size());
        pipeline.add(0, "Checkout Git");
        System.out.println(pipeline + " size=" + pipeline.size());
        pipeline.add(2, "Run Unit Tests");
        System.out.println(pipeline + " size=" + pipeline.size());
    }

    private static void task13() {
        ArrayList<Integer> speeds = new ArrayList<>(List.of(60, 85, 110, 95, 130));
        System.out.println("Перший: " + speeds.get(0) + ", центральний: " + speeds.get(speeds.size() / 2)
                + ", останній: " + speeds.get(speeds.size() - 1));
        for (int i = 0; i < speeds.size(); i++) {
            if (speeds.get(i) > 100) {
                Integer old = speeds.set(i, 100);
                System.out.println("Індекс " + i + ": було " + old + ", стало 100");
            }
        }
        System.out.println("Результат: " + speeds);
    }

    private static void task14() {
        SimpleArrayList list = new SimpleArrayList();
        for (int i = 1; i <= 12; i++) {
            list.add("Item-" + i);
        }
        System.out.println("size = " + list.size() + ", capacity = " + list.getCapacity());
        System.out.println("get(11) = " + list.get(11));
    }

    private static void task15() {
        ArrayList<String> logs = new ArrayList<>(500);
        logs.add("log-1");
        logs.add("log-2");
        logs.ensureCapacity(1000);
        logs.trimToSize();
        System.out.println("Список з початковою ємністю 500 і ensureCapacity(1000), після trimToSize size = " + logs.size());
        System.out.println("Заздалегідь відома ємність дозволяє уникнути зайвих System.arraycopy під час росту.");
    }

    public static ArrayList<Integer> extractPassedScores(List<Integer> allScores, int minPassScore) {
        ArrayList<Integer> passed = new ArrayList<>();
        for (int i = 0; i < allScores.size(); i++) {
            if (allScores.get(i) >= minPassScore) {
                passed.add(allScores.get(i));
            }
        }
        return passed;
    }

    private static void task16() {
        ArrayList<Integer> scores = new ArrayList<>(List.of(45, 88, 92, 59, 74, 100, 38, 65));
        ArrayList<Integer> passed = extractPassedScores(scores, 60);
        System.out.println("Усього: " + scores.size() + ", зараховано: " + passed.size() + ", відраховано: "
                + (scores.size() - passed.size()));
        System.out.println("Зараховані: " + passed);
    }

    // ===== Блок 3: Основні методи =====

    private static void task17() {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 1, 40, 2));
        numbers.remove(1);
        System.out.println("remove(1) видалив елемент за індексом 1 (число 20): " + numbers);
        numbers.remove(Integer.valueOf(1));
        numbers.remove(Integer.valueOf(2));
        System.out.println("remove(Integer.valueOf(1)) та remove(Integer.valueOf(2)): " + numbers);
    }

    public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (String item : list) {
            if (item.equals(target)) {
                count++;
            }
        }
        return count;
    }

    private static void task18() {
        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));
        System.out.println("contains(Kotlin): " + langs.contains("Kotlin") + ", contains(Rust): " + langs.contains("Rust"));
        System.out.println("indexOf(Java): " + langs.indexOf("Java") + ", lastIndexOf(Java): " + langs.lastIndexOf("Java"));
        System.out.println("Кількість Java: " + countOccurrences(langs, "Java"));
    }

    private static void task19() {
        ArrayList<String> cart = new ArrayList<>();
        System.out.println("Спочатку: isEmpty = " + cart.isEmpty() + ", size = " + cart.size());
        cart.add("Хліб");
        cart.add("Молоко");
        cart.add("Сир");
        cart.add("Кава");
        System.out.println("Після додавання: isEmpty = " + cart.isEmpty() + ", size = " + cart.size());
        cart.clear();
        System.out.println("Після clear(): isEmpty = " + cart.isEmpty() + ", size = " + cart.size()
                + " (усі комірки Object[] занульовано, size скинуто в 0)");
    }

    private static void task20() {
        ArrayList<String> cities = new ArrayList<>(List.of("Київ", "Львів", "Одеса", "Харків", "Дніпро"));
        Object[] objArray = cities.toArray();
        String[] strArray = cities.toArray(new String[0]);
        System.out.println("Object[]: " + Arrays.toString(objArray));
        System.out.println("String[]: " + Arrays.toString(strArray));
        ArrayList<String> back = new ArrayList<>(Arrays.asList(strArray));
        System.out.println("Назад у ArrayList: " + back);
    }

    public static void manageTaskList() {
        ArrayList<String> tasks = new ArrayList<>();
        System.out.println("Порожній: " + tasks.isEmpty());
        for (int i = 1; i <= 5; i++) {
            tasks.add("Задача " + i);
        }
        tasks.add(0, "Термінова задача");
        System.out.println(tasks);
        System.out.println("get(2) = " + tasks.get(2));
        tasks.set(2, "Задача 2 (оновлена)");
        System.out.println("contains('Задача 4'): " + tasks.contains("Задача 4"));
        tasks.remove("Задача 4");
        tasks.remove(0);
        System.out.println(tasks + ", size = " + tasks.size());
        System.out.println("toArray: " + Arrays.toString(tasks.toArray()));
        tasks.clear();
        System.out.println("Після clear(): " + tasks);
    }

    private static void task21() {
        manageTaskList();
    }

    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }

    private static void task22() {
        System.out.println(deduplicate(new ArrayList<>(List.of(5, 12, 5, 8, 12, 20, 5))));
        System.out.println(deduplicate(new ArrayList<>(List.of("a", "b", "a", "c", "b"))));
    }

    private static void task23() {
        ArrayList<String> listA = new ArrayList<>(List.of("Олена", "Іван", "Марія", "Петро"));
        ArrayList<String> listB = new ArrayList<>(List.of("Іван", "Петро", "Софія"));
        ArrayList<String> both = new ArrayList<>(listA);
        both.retainAll(listB);
        ArrayList<String> onlyA = new ArrayList<>(listA);
        onlyA.removeAll(listB);
        System.out.println("Склали обидва іспити: " + both);
        System.out.println("Склали лише Java: " + onlyA);
    }

    public static int replaceAllValues(List<String> list, String oldValue, String newValue) {
        int replaced = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                replaced++;
            }
        }
        return replaced;
    }

    private static void task24() {
        ArrayList<String> list = new ArrayList<>(List.of("red", "green", "red", "blue", "red"));
        int replaced = replaceAllValues(list, "red", "black");
        System.out.println("Замін: " + replaced + ", список: " + list);
    }

    // ===== Блок 4: var, ієрархія, Iterator =====

    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        var list2 = new ArrayList<Integer>();
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));
        list1.add(1);
        list2.add(2);
        names.add("Віра");
        // list1.add("текст"); // помилка компіляції: очікується Integer
        System.out.println(list1 + " " + list2 + " " + names);
    }

    private static void task25() {
        demonstrateTypeInference();
    }

    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>(); // ArrayList<Object>
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);
        try {
            for (int i = 0; i < unsafeList.size(); i++) {
                Integer number = (Integer) unsafeList.get(i);
                System.out.println("Елемент " + i + " = " + number);
            }
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: у списку різнорідні типи, бо var + <> вивели ArrayList<Object>");
        }
        var safeList = new ArrayList<Integer>();
        safeList.add(42);
        System.out.println("Безпечний список: " + safeList);
    }

    private static void task26() {
        demonstrateVarDiamondDanger();
    }

    public static void exploreCollectionHierarchy() {
        Object[] collections = {
                new ArrayList<String>(), new LinkedList<String>(), new Vector<String>(), new Stack<String>(),
                new HashSet<String>(), new ArrayDeque<String>()
        };
        for (Object c : collections) {
            System.out.println(c.getClass().getSimpleName() + ": Iterable=" + (c instanceof Iterable)
                    + ", Collection=" + (c instanceof Collection) + ", List=" + (c instanceof List)
                    + ", Set=" + (c instanceof java.util.Set) + ", Queue=" + (c instanceof java.util.Queue));
        }
    }

    private static void task27() {
        exploreCollectionHierarchy();
    }

    public static <E> void printElements(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
    }

    public static <E> void printSummary(Collection<E> collection) {
        System.out.println("size = " + collection.size() + ", isEmpty = " + collection.isEmpty());
    }

    public static <E> E getFirstAndLast(List<E> list) {
        System.out.println("Перший: " + list.get(0) + ", останній: " + list.get(list.size() - 1));
        return list.get(0);
    }

    private static void task28() {
        List<List<String>> lists = new ArrayList<>();
        lists.add(new ArrayList<>(List.of("a", "b", "c")));
        lists.add(new LinkedList<>(List.of("d", "e", "f")));
        lists.add(new Vector<>(List.of("g", "h", "i")));
        Stack<String> stack = new Stack<>();
        stack.push("j");
        stack.push("k");
        lists.add(stack);
        for (List<String> list : lists) {
            System.out.println("--- " + list.getClass().getSimpleName() + " ---");
            printElements(list);
            printSummary(list);
            getFirstAndLast(list);
        }
    }

    private static void task29() {
        ArrayList<String> arrayList = new ArrayList<>(List.of("a", "b", "c"));
        System.out.println("ArrayList.get(1) = " + arrayList.get(1));
        LinkedList<String> linkedList = new LinkedList<>(List.of("b", "c"));
        linkedList.addFirst("a");
        linkedList.addLast("d");
        System.out.println("LinkedList: " + linkedList);
        Vector<String> vector = new Vector<>();
        vector.addElement("x");
        vector.addElement("y");
        System.out.println("Vector.elementAt(1) = " + vector.elementAt(1));
        Stack<String> stack = new Stack<>();
        stack.push("Кобзар");
        stack.push("Лісова пісня");
        stack.push("Захар Беркут");
        System.out.println("Stack peek: " + stack.peek());
        while (!stack.isEmpty()) {
            System.out.println("pop: " + stack.pop());
        }
    }

    private static void task30() {
        ArrayList<String> modules = new ArrayList<>(List.of("Core Java", "OOP", "Collections", "Streams", "Multithreading"));
        Iterator<String> it = modules.iterator();
        int totalChars = 0;
        while (it.hasNext()) {
            String module = it.next();
            System.out.println(module);
            totalChars += module.length();
        }
        System.out.println("Сумарна кількість символів: " + totalChars);
    }

    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < 0) {
                it.remove();
            }
        }
    }

    private static void task31() {
        ArrayList<Integer> data = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));
        try {
            for (Integer x : data) {
                if (x < 0) {
                    data.remove(x);
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException: пряма зміна списку порушила modCount ітератора for-each");
        }
        ArrayList<Integer> safe = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));
        removeNegativesWithIterator(safe);
        System.out.println("Після Iterator.remove(): " + safe);
    }

    private static void task32() {
        ArrayList<String> logs = new ArrayList<>(List.of("INFO: Start", "DEBUG: Init", "ERROR: Timeout", "DEBUG: Retry", "INFO: Done"));
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("DEBUG:")) {
                it.remove();
            }
        }
        System.out.println("Без DEBUG: " + logs);
        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String line = listIt.next();
            if (line.startsWith("ERROR")) {
                listIt.set("CRITICAL ERROR: Timeout");
            }
        }
        System.out.print("Назад: ");
        while (listIt.hasPrevious()) {
            System.out.print(listIt.previous() + " | ");
        }
        System.out.println();
        System.out.println("Результат: " + logs);
    }

    // ===== Блок 5 =====

    public static void splitEvenAndOdd(List<Integer> source, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        while (it.hasNext()) {
            Integer n = it.next();
            if (n % 2 == 0) {
                evens.add(n);
            } else {
                odds.add(n);
            }
        }
    }

    private static int maxOf(List<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (int n : list) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    private static void task33() {
        List<Integer> source = new ArrayList<>(List.of(12, 7, 33, 8, 90, 15, 4));
        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        splitEvenAndOdd(source, evens, odds);
        System.out.println("Парні: " + evens + " (size " + evens.size() + ", max " + maxOf(evens) + ")");
        System.out.println("Непарні: " + odds + " (size " + odds.size() + ", max " + maxOf(odds) + ")");
    }

    public static int removeInRange(List<Integer> list, int min, int max) {
        int removed = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int value = it.next();
            if (value >= min && value <= max) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    private static void task34() {
        List<Integer> list = new ArrayList<>(List.of(5, 12, 18, 25, 30, 41, 7, 19, 60, 33));
        int removed = removeInRange(list, 10, 30);
        System.out.println("Видалено: " + removed + ", залишилось: " + list);
    }

    public static <T> void reverseInPlace(List<T> list) {
        for (int i = 0; i < list.size() / 2; i++) {
            int j = list.size() - 1 - i;
            T temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
        }
    }

    private static void task35() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7));
        reverseInPlace(list);
        System.out.println(list);
    }

    public static String[] mergeUniqueToArray(List<String> first, List<String> second) {
        var merged = new ArrayList<String>();
        for (String item : first) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        for (String item : second) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        return merged.toArray(new String[0]);
    }

    private static void task36() {
        String[] result = mergeUniqueToArray(List.of("a", "b", "c"), List.of("b", "d", "a", "e"));
        System.out.println(Arrays.toString(result));
    }

    public static <T> void rotateRight(List<T> list, int k) {
        for (int i = 0; i < k; i++) {
            if (!list.isEmpty()) {
                T last = list.remove(list.size() - 1);
                list.add(0, last);
            }
        }
    }

    private static void task37() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        rotateRight(list, 2);
        System.out.println(list);
    }

    private static void task38() {
        List<String> receiptLines = List.of("Хліб: 35", "Молоко: 48", "Помилка сканера: N/A", "Кава: 240", "Пакет: 5", "Сир: 185");
        var prices = new ArrayList<Integer>();
        for (String line : receiptLines) {
            String number = line.substring(line.indexOf(':') + 1).trim();
            try {
                prices.add(Integer.parseInt(number));
            } catch (NumberFormatException e) {
                System.out.println("Рядок '" + line + "' пропущено");
            }
        }
        System.out.println("Усі ціни: " + prices);
        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) {
                it.remove();
            }
        }
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        System.out.println("Покупки від 40 грн: " + prices + ", разом: " + total + " грн");
    }

    private static void task39() {
        int n = 20_000;
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            arrayList.add(0, i);
        }
        double arrayInsertMs = (System.nanoTime() - start) / 1_000_000.0;
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            linkedList.add(0, i);
        }
        double linkedInsertMs = (System.nanoTime() - start) / 1_000_000.0;
        System.out.println(String.format(java.util.Locale.US, "Вставка %d елементів на початок: ArrayList %.2f мс, LinkedList %.2f мс", n, arrayInsertMs, linkedInsertMs));

        int reads = 5_000;
        long sink = 0;
        start = System.nanoTime();
        for (int i = 0; i < reads; i++) {
            sink += arrayList.get(arrayList.size() / 2);
        }
        double arrayGetMs = (System.nanoTime() - start) / 1_000_000.0;
        start = System.nanoTime();
        for (int i = 0; i < reads; i++) {
            sink += linkedList.get(linkedList.size() / 2);
        }
        double linkedGetMs = (System.nanoTime() - start) / 1_000_000.0;
        System.out.println(String.format(java.util.Locale.US, "Читання get(size/2) %d разів: ArrayList %.2f мс, LinkedList %.2f мс (контрольна сума %d)", reads, arrayGetMs, linkedGetMs, sink));
        System.out.println("ArrayList повільніший на вставці на початок (кожного разу копіюється масив), але миттєво читає за індексом; LinkedList навпаки.");
    }

    private static void task40() {
        System.out.println("Завдання 40: коміт та Push у GitHub.");
        System.out.println("1. IntelliJ: Ctrl+K, зняти галочку Amend, вибрати файли, ввести повідомлення, Commit.");
        System.out.println("2. Ctrl+Shift+K -> Push.");
        System.out.println("3. Перевірити файли в репозиторії у браузері.");
    }
}

class SimpleArrayList {
    private Object[] data = new Object[10];
    private int size = 0;

    public void add(Object element) {
        if (size == data.length) {
            int newCapacity = data.length + (data.length >> 1);
            Object[] newData = new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
        data[size++] = element;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }
}