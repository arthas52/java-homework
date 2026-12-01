package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Practice12 {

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

    static String f(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    // ===== Блок 1: Основи множин =====

    private static void task1() {
        Set<String> langs = new HashSet<>();
        String[] items = {"Java", "Python", "C++", "Java", "Kotlin", "Python"};
        for (String item : items) {
            System.out.println("add(" + item + ") -> " + langs.add(item));
        }
        System.out.println("size = " + langs.size());
        System.out.println("contains(Java): " + langs.contains("Java") + ", contains(Rust): " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Після remove(C++): " + langs);
    }

    private static void task2() {
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hash = new HashSet<>(Arrays.asList(cities));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(cities));
        Set<String> tree = new TreeSet<>(Arrays.asList(cities));
        System.out.println("HashSet:       " + hash + "  // порядок визначається хеш-кодами");
        System.out.println("LinkedHashSet: " + linked + "  // порядок першої появи");
        System.out.println("TreeSet:       " + tree + "  // відсортовано за алфавітом");
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    private static void task3() {
        List<String> rawLogs = new ArrayList<>(List.of("192.168.1.10", "10.0.0.5", "192.168.1.10", "172.16.0.1", "10.0.0.5",
                "192.168.1.10", "8.8.8.8", "172.16.0.1", "1.1.1.1", "8.8.8.8", "192.168.1.20", "1.1.1.1"));
        List<String> unique = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size() + ", після: " + unique.size() + ", відкинуто дублікатів: "
                + (rawLogs.size() - unique.size()));
        System.out.println(unique);
    }

    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }

    private static void task4() {
        System.out.println("Перший дублікат: " + findFirstDuplicate(List.of("R-1", "R-2", "R-3", "R-2", "R-1")));
        System.out.println("Унікальний список: " + findFirstDuplicate(List.of("R-1", "R-2", "R-3")));
    }

    private static void task5() {
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String[] words = text.replaceAll("[^\\p{L}\\s]", "").toLowerCase().split("\\s+");
        TreeSet<String> unique = new TreeSet<>(Arrays.asList(words));
        System.out.println("Усього слів: " + words.length + ", унікальних: " + unique.size());
        System.out.println("Перше за алфавітом: " + unique.first() + ", останнє: " + unique.last());
        System.out.println("Лексичне різноманіття: " + f((double) unique.size() / words.length * 100) + "%");
        System.out.println(unique);
    }

    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase());
    }

    private static void task6() {
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        hash.add(null);
        hash.add(null);
        linked.add(null);
        System.out.println("HashSet з null: size = " + hash.size() + ", LinkedHashSet з null: size = " + linked.size());
        try {
            new TreeSet<String>().add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet: NullPointerException при додаванні null");
        }
        Set<String> codes = new HashSet<>();
        System.out.println("SALE10: " + registerPromoCode(codes, "sale10"));
        System.out.println("SALE10 ще раз: " + registerPromoCode(codes, "SALE10"));
        System.out.println("null: " + registerPromoCode(codes, null));
        System.out.println("'  ': " + registerPromoCode(codes, "  "));
    }

    private static void task7() {
        TreeSet<Double> temps = new TreeSet<>(List.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("Мінімум: " + temps.first() + ", максимум: " + temps.last());
        System.out.println("Нижче 20: " + temps.headSet(20.0));
        System.out.println("Від 25 і вище: " + temps.tailSet(25.0));
        System.out.println("[15; 32): " + temps.subSet(15.0, 32.0));
        System.out.println("ceiling(20.0) = " + temps.ceiling(20.0) + ", floor(20.0) = " + temps.floor(20.0));
    }

    private static void task8() {
        int n = 100_000;
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < n; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }
        int queries = 2_000;
        int found = 0;
        long start = System.nanoTime();
        for (int i = 0; i < queries; i++) {
            if (arrayList.contains(90_000 + i)) {
                found++;
            }
        }
        double listMs = (System.nanoTime() - start) / 1_000_000.0;
        start = System.nanoTime();
        for (int i = 0; i < queries; i++) {
            if (hashSet.contains(90_000 + i)) {
                found++;
            }
        }
        double setMs = Math.max((System.nanoTime() - start) / 1_000_000.0, 0.001);
        System.out.println(queries + " запитів contains: ArrayList " + f(listMs) + " мс, HashSet " + f(setMs)
                + " мс (знайдено " + found + ")");
        System.out.println("HashSet швидший у " + f(listMs / setMs) + " раз(ів)");
    }

    // ===== Блок 2: Теорія множин =====

    private static void task9() {
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("A ∪ B = " + SetMathUtils.union(a, b));
        System.out.println("A ∩ B = " + SetMathUtils.intersection(a, b));
        System.out.println("A \\ B = " + SetMathUtils.difference(a, b));
        System.out.println("A △ B = " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("Вихідні множини: A = " + a + ", B = " + b);
    }

    private static void task10() {
        Set<String> vacancy = new HashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring"));
        Set<String> c1 = new HashSet<>(List.of("Java", "SQL", "Git"));
        Set<String> c2 = new HashSet<>(List.of("Java", "Spring", "Docker", "Git", "SQL"));
        Set<String> c3 = new HashSet<>(List.of("Python", "Git"));
        List<Set<String>> candidates = List.of(c1, c2, c3);
        for (int i = 0; i < candidates.size(); i++) {
            Set<String> candidate = candidates.get(i);
            Set<String> inter = SetMathUtils.intersection(candidate, vacancy);
            Set<String> union = SetMathUtils.union(candidate, vacancy);
            double jaccard = union.isEmpty() ? 1.0 : (double) inter.size() / union.size();
            System.out.println("Кандидат " + (i + 1) + ": Жаккар = " + f(jaccard * 100) + "%, не вистачає: "
                    + SetMathUtils.difference(vacancy, candidate));
        }
    }

    public static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    public static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    private static void task11() {
        Set<String> user = new HashSet<>(List.of("READ", "WRITE", "EXPORT"));
        Set<String>[] scenarios = new Set[]{
                new HashSet<>(List.of("READ", "WRITE")),
                new HashSet<>(List.of("READ", "DELETE", "ADMIN")),
                new HashSet<String>()
        };
        for (Set<String> required : scenarios) {
            System.out.println("Вимоги " + required + ": доступ = " + hasAccess(user, required)
                    + ", не вистачає " + getMissingPermissions(user, required));
        }
    }

    private static void task12() {
        Set<BrokenPoint2D> broken = new HashSet<>();
        Set<ValidPoint2D> valid = new HashSet<>();
        int[][] coords = {{0, 0}, {3, 4}, {0, 0}, {3, 4}};
        for (int[] c : coords) {
            broken.add(new BrokenPoint2D(c[0], c[1]));
            valid.add(new ValidPoint2D(c[0], c[1]));
        }
        System.out.println("HashSet<BrokenPoint2D>: " + broken.size() + " (дублікати проліза!)");
        System.out.println("HashSet<ValidPoint2D>:  " + valid.size());
        System.out.println("contains(new ValidPoint2D(3, 4)): " + valid.contains(new ValidPoint2D(3, 4)));
        System.out.println("contains(new BrokenPoint2D(3, 4)): " + broken.contains(new BrokenPoint2D(3, 4)));
    }

    private static void task13() {
        Set<StudentRecord> students = new HashSet<>();
        students.add(new StudentRecord("ST-1", "Олена", 4.5));
        students.add(new StudentRecord("ST-2", "Іван", 4.0));
        students.add(new StudentRecord("ST-3", "Марія", 4.8));
        System.out.println("ST-2 (інший gpa) додано: " + students.add(new StudentRecord("ST-2", "Іван Петренко", 3.2)));
        students.add(new StudentRecord("ST-4", "Петро", 3.9));
        System.out.println("Розмір реєстру: " + students.size());
    }

    private static void task14() {
        Set<MutableTag> set = new HashSet<>();
        MutableTag tag = new MutableTag("java");
        set.add(tag);
        System.out.println("Спочатку: contains = " + set.contains(tag));
        tag.setLabel("kotlin");
        System.out.println("Після зміни label: contains = " + set.contains(tag) + ", remove = " + set.remove(tag)
                + ", size = " + set.size() + " (об'єкт «загубився»)");
        // Правильний спосіб оновлення: видалити -> змінити -> додати знову
        MutableTag good = new MutableTag("java");
        Set<MutableTag> safe = new HashSet<>();
        safe.add(good);
        safe.remove(good);
        good.setLabel("kotlin");
        safe.add(good);
        System.out.println("Безпечне оновлення: contains = " + safe.contains(good));
    }

    private static void task15() {
        List<ServerNode> nodes = List.of(new ServerNode("alpha", 20, 0.7), new ServerNode("beta", 20, 0.4),
                new ServerNode("gamma", 5, 0.9), new ServerNode("delta", 50, 0.2));
        TreeSet<ServerNode> byPing = new TreeSet<>(nodes);
        TreeSet<ServerNode> byLoad = new TreeSet<>(Comparator.comparingDouble(ServerNode::getCpuLoad).reversed()
                .thenComparing(ServerNode::getHostName));
        byLoad.addAll(nodes);
        System.out.println("За пінгом (Comparable): " + byPing);
        System.out.println("За навантаженням CPU (Comparator): " + byLoad);
    }

    private static void task16() {
        int[][] raw = {{1, 0}, {0, 1}, {2, 0}, {0, 3}, {1, 0}, {1, 1}, {-1, 1}, {0, 0}};
        Set<IntVector2D> vectors = new LinkedHashSet<>();
        for (int[] r : raw) {
            vectors.add(new IntVector2D(r[0], r[1]));
        }
        List<IntVector2D> list = new ArrayList<>(vectors);
        System.out.println("Унікальні вектори: " + list);
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                IntVector2D u = list.get(i);
                IntVector2D v = list.get(j);
                if (u.norm() > 0 && v.norm() > 0 && u.dotProduct(v) == 0) {
                    System.out.println("Перпендикулярна пара: " + u + " ⟂ " + v);
                }
            }
        }
    }

    // ===== Блок 3: Iterator =====

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println(title + ":");
        Iterator<T> it = collection.iterator();
        int index = 1;
        while (it.hasNext()) {
            System.out.println("  " + index++ + ". " + it.next());
        }
    }

    private static void task17() {
        List<String> names = List.of("Меркурій", "Венера", "Земля", "Марс");
        printViaIterator(new ArrayList<>(names), "ArrayList");
        printViaIterator(new HashSet<>(names), "HashSet");
        printViaIterator(new LinkedHashSet<>(names), "LinkedHashSet");
        printViaIterator(new TreeSet<>(names), "TreeSet");
    }

    private static void task18() {
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n);
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException: змінено список під час for-each (modCount != expectedModCount)");
        }
        List<Integer> fresh = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = fresh.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Після Iterator.remove(): " + fresh);
    }

    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            if (it.next().getIdleMinutes() > maxIdleMinutes) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    private static void task19() {
        Set<UserSession> sessions = new HashSet<>();
        int[] idle = {2, 15, 45, 60, 90, 120, 5};
        for (int i = 0; i < idle.length; i++) {
            sessions.add(new UserSession("TOKEN-" + (i + 1), idle[i]));
        }
        System.out.println("Активних сесій: " + sessions.size());
        int removed = purgeExpiredSessions(sessions, 30);
        System.out.println("Видалено прострочених: " + removed + ", залишилось: " + sessions.size());
    }

    private static void task20() {
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Прямий маршрут:");
        while (lit.hasNext()) {
            int index = lit.nextIndex();
            System.out.println("  " + index + ". " + lit.next());
        }
        System.out.println("Зворотний маршрут:");
        while (lit.hasPrevious()) {
            int index = lit.previousIndex();
            System.out.println("  " + index + ". " + lit.previous());
        }
    }

    private static void task21() {
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String command = lit.next();
            if (command.equals("ERROR_TEMP")) {
                lit.set("RETRY");
            }
            if (command.equals("LOAD")) {
                lit.add("VALIDATE");
            }
        }
        System.out.println(commands);
    }

    public static int cleanWithIterator(List<Double> data) {
        int removed = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double v = it.next();
            if (v == null || Double.isNaN(v) || v < 0 || v > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void cleanWithRemoveIf(List<Double> data) {
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
    }

    private static void task22() {
        List<Double> source = Arrays.asList(12.5, Double.NaN, 45.0, -7.0, 88.8, 150.0, 33.3, null, 99.9, 0.0, 250.0, 61.2);
        List<Double> a = new ArrayList<>(source);
        List<Double> b = new ArrayList<>(source);
        int removed = cleanWithIterator(a);
        cleanWithRemoveIf(b);
        System.out.println("Iterator: видалено " + removed + " -> " + a);
        System.out.println("removeIf: " + b);
        System.out.println("Результати збігаються: " + a.equals(b));
        double sum = 0;
        for (double v : a) {
            sum += v;
        }
        System.out.println("Середнє валідних: " + f(sum / a.size()));
    }

    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        int removed = 0;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    private static void task23() {
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        int removed = removeDuplicatesInPlace(tags);
        System.out.println("Видалено дублікатів: " + removed + ", список: " + tags);
    }

    public static List<Integer> mergeSortedUnique(List<Integer> a, List<Integer> b) {
        Iterator<Integer> ia = a.iterator();
        Iterator<Integer> ib = b.iterator();
        Integer x = ia.hasNext() ? ia.next() : null;
        Integer y = ib.hasNext() ? ib.next() : null;
        List<Integer> result = new ArrayList<>();
        Integer last = null;
        while (x != null || y != null) {
            Integer take;
            if (y == null || (x != null && x <= y)) {
                take = x;
                x = ia.hasNext() ? ia.next() : null;
            } else {
                take = y;
                y = ib.hasNext() ? ib.next() : null;
            }
            if (last == null || !take.equals(last)) {
                result.add(take);
                last = take;
            }
        }
        return result;
    }

    private static void task24() {
        System.out.println(mergeSortedUnique(List.of(1, 4, 7, 12, 20), List.of(2, 4, 9, 12, 15, 25)));
    }

    // ===== Блок 4: Iterable та повторення =====

    private static void task25() {
        ArithmeticProgression progression = new ArithmeticProgression(3.0, 2.5, 8);
        double sum = 0;
        for (double term : progression) {
            System.out.print(term + " ");
            sum += term;
        }
        System.out.println();
        double formula = 8 * (2 * 3.0 + 7 * 2.5) / 2;
        System.out.println("Сума ітератором: " + f(sum) + ", за формулою: " + f(formula));
    }

    private static void task26() {
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Intro", "Band A", 185));
        playlist.addSong(new Song("Sunrise", "Band B", 240));
        System.out.println("Дублікат додано: " + playlist.addSong(new Song("Intro", "Band A", 185)));
        playlist.getTracksCopy().clear();
        int total = 0;
        for (Song song : playlist) {
            System.out.println("  " + song);
            total += song.getDurationSec();
        }
        System.out.println("Треків: " + playlist.size() + ", загальна тривалість: " + total + " с");
    }

    private static void task27() {
        List<AbstractShape> shapes = new ArrayList<>(List.of(new Circle("C1", 1.5), new Circle("C2", 3.0),
                new Rectangle("R1", 2, 3), new Rectangle("R2", 5, 4), new FixedStampSquare("S1", 3), new FixedStampSquare("S2", 6)));
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            if (it.next().area() < 15.0) {
                it.remove();
            }
        }
        for (AbstractShape shape : shapes) {
            if (shape instanceof Scalable sc) {
                sc.scale(1.5);
            }
            System.out.println(shape.getName() + ": площа " + f(shape.area()));
        }
    }

    private static void task28() {
        Set<FinancialAsset> portfolio = new LinkedHashSet<>();
        portfolio.add(new GovernmentBond("OVDP-1", 100000, 3.5));
        portfolio.add(new TechStock("NVDA", 50000, 12.0));
        System.out.println("Дублікат NVDA додано: " + portfolio.add(new TechStock("NVDA", 99999, 1.0)));
        portfolio.add(new GovernmentBond("OVDP-2", 80000, 15.5));
        Iterator<FinancialAsset> it = portfolio.iterator();
        while (it.hasNext()) {
            if (it.next().annualYieldPercent() < 5.0) {
                it.remove();
            }
        }
        double profit = 0;
        for (FinancialAsset asset : portfolio) {
            profit += asset.calculateAnnualProfit();
            System.out.println(asset.getTicker() + ": " + f(asset.calculateAnnualProfit()) + " грн");
        }
        System.out.println("Річний прибуток портфеля: " + f(profit) + " грн");
    }

    private static void task29() {
        Set<Integer> primes = new TreeSet<>();
        for (int p : new PrimeNumberGenerator(100)) {
            System.out.print(p + " ");
            primes.add(p);
        }
        System.out.println();
        for (int p : primes) {
            if (primes.contains(84 - p)) {
                System.out.println("Гольдбах: 84 = " + p + " + " + (84 - p));
                break;
            }
        }
    }

    private static void task30() {
        List<StudentGpa> students = List.of(new StudentGpa("Олена", 95), new StudentGpa("Іван", 82),
                new StudentGpa("Марія", 91), new StudentGpa("Петро", 70));
        Iterator<StudentGpa> good = new FilteredIterator<>(students.iterator(), s -> s.getGpa() >= 90);
        while (good.hasNext()) {
            System.out.println("Відмінник: " + good.next());
        }
        Set<Integer> numbers = new TreeSet<>(List.of(5, 7, 14, 20, 21, 33, 49));
        Iterator<Integer> sevens = new FilteredIterator<>(numbers.iterator(), n -> n % 7 == 0);
        System.out.print("Кратні 7: ");
        while (sevens.hasNext()) {
            System.out.print(sevens.next() + " ");
        }
        System.out.println();
    }

    private static void task31() {
        Set<Book> books = new HashSet<>();
        books.add(new Book("111", "Кобзар", 1840));
        books.add(new Book("222", "Java Core", 2019));
        books.add(new Book("111", "Кобзар (дубль)", 1999));
        books.add(new Book("333", "Clean Code", 2008));
        books.add(new Book("444", "Effective Java", 2018));
        books.add(new Book("555", "Spring in Action", 2022));
        System.out.println("Унікальних книг: " + books.size());
        TreeSet<Book> sorted = new TreeSet<>(Comparator.comparingInt(Book::getYear).reversed().thenComparing(Book::getTitle));
        sorted.addAll(books);
        Iterator<Book> it = sorted.iterator();
        while (it.hasNext()) {
            if (it.next().getYear() < 2015) {
                it.remove();
            }
        }
        for (Book book : sorted) {
            System.out.println("  " + book);
        }
    }

    private static void task32() {
        SmartHomeHub hub = new SmartHomeHub();
        hub.addSensor(new TempSensor("T-1", true));
        hub.addSensor(new MotionSensor("M-1", false));
        hub.addSensor(new SmokeSensor("S-1", true));
        hub.addSensor(new TempSensor("T-1", true));
        System.out.println("Датчиків у хабі: " + hub.size());
        hub.removeOfflineSensors();
        hub.calibrateAllSupported();
        System.out.println("Після очищення: " + hub.size());
    }

    // ===== Блок 5 =====

    public static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    public static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> result = SetMathUtils.difference(friendOfFriendSet, myFriends);
        result.remove(user);
        return result;
    }

    private static void task33() {
        Set<String> alex = new HashSet<>(List.of("Maria", "Bohdan"));
        Set<String> maria = new HashSet<>(List.of("Alex", "Olena", "Bohdan"));
        Set<String> bohdan = new HashSet<>(List.of("Alex", "Maria", "Dmytro"));
        Set<String> olena = new HashSet<>(List.of("Maria"));
        System.out.println("Спільні друзі Alex і Maria: " + mutualFriends(alex, maria));
        Set<String> friendsOfFriends = new HashSet<>(maria);
        friendsOfFriends.addAll(bohdan);
        System.out.println("Можливо, Alex знає: " + suggestedFriends("Alex", alex, friendsOfFriends));
        Set<String> all = new HashSet<>();
        for (Set<String> group : List.of(alex, maria, bohdan, olena)) {
            all.addAll(group);
        }
        System.out.println("Розмір мережі: " + all.size());
    }

    private static void task34() {
        int[][] matrix = {
                {3, 0, 7, 9, 3},
                {1, 5, 0, 2, 7},
                {9, 4, 6, 0, 8},
                {3, 7, 1, 5, 0}
        };
        TreeSet<Integer> unique = new TreeSet<>();
        Set<Integer> firstRow = new HashSet<>();
        Set<Integer> lastRow = new HashSet<>();
        List<String> zeros = new ArrayList<>();
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                unique.add(matrix[r][c]);
                if (r == 0) {
                    firstRow.add(matrix[r][c]);
                }
                if (r == matrix.length - 1) {
                    lastRow.add(matrix[r][c]);
                }
                if (matrix[r][c] == 0) {
                    zeros.add("zero");
                }
            }
        }
        System.out.println("Унікальні елементи: " + unique);
        System.out.println("У першому і останньому рядку: " + SetMathUtils.intersection(firstRow, lastRow));
        int index = 0;
        ListIterator<String> lit = zeros.listIterator();
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (matrix[r][c] == 0) {
                    lit.next();
                    lit.set("[row=" + r + ", col=" + c + "]");
                }
            }
        }
        System.out.println("Нульові елементи: " + zeros);
    }

    private static void task35() {
        Set<String> blacklist = new HashSet<>(List.of("spam.biz", "fake.xyz"));
        List<EmailMessage> inbox = new ArrayList<>(List.of(
                new EmailMessage("1", "gmail.com", "Привіт", 0.1),
                new EmailMessage("2", "spam.biz", "Виграш!", 0.5),
                new EmailMessage("3", "ukr.net", "Знижки", 0.9),
                new EmailMessage("1", "gmail.com", "Привіт (дубль)", 0.1),
                new EmailMessage("4", "company.ua", "Звіт", 0.2),
                new EmailMessage("5", "fake.xyz", "Бонус", 0.3)));
        Set<String> seen = new HashSet<>();
        int byDomain = 0;
        int bySpam = 0;
        int byDuplicate = 0;
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage m = it.next();
            if (blacklist.contains(m.getSenderDomain())) {
                byDomain++;
                it.remove();
            } else if (m.getSpamScore() >= 0.8) {
                bySpam++;
                it.remove();
            } else if (!seen.add(m.getId())) {
                byDuplicate++;
                it.remove();
            }
        }
        System.out.println("Доставлено: " + inbox.size() + ", відфільтровано: домен " + byDomain + ", спам " + bySpam
                + ", дублікати " + byDuplicate);
    }

    private static void task36() {
        TreeSet<Interval> intervals = new TreeSet<>();
        intervals.add(new Interval(1, 4));
        intervals.add(new Interval(2, 6));
        intervals.add(new Interval(8, 10));
        intervals.add(new Interval(9, 12));
        intervals.add(new Interval(1, 4));
        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> it = intervals.iterator();
        Interval current = it.next();
        while (it.hasNext()) {
            Interval next = it.next();
            if (next.getStart() <= current.getEnd()) {
                current = new Interval(current.getStart(), Math.max(current.getEnd(), next.getEnd()));
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        double total = 0;
        for (Interval interval : merged) {
            total += interval.getEnd() - interval.getStart();
        }
        System.out.println("Об'єднані інтервали: " + merged + ", сумарна довжина: " + f(total));
    }

    private static void task37() {
        Set<AbstractFlight> schedule = new LinkedHashSet<>();
        schedule.add(new DomesticFlight("PS-101", 20));
        schedule.add(new InternationalCharterFlight("LH-202", 40, "Німеччина"));
        schedule.add(new InternationalCharterFlight("FR-303", 200, "Польща"));
        schedule.add(new DomesticFlight("PS-102", 240));
        schedule.add(new InternationalCharterFlight("AF-404", 10, "Франція"));
        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            AbstractFlight flight = it.next();
            if (flight.getDelayMinutes() > 180) {
                System.out.println("Скасовано: " + flight.getFlightCode());
                it.remove();
            }
        }
        TreeSet<String> countries = new TreeSet<>();
        for (AbstractFlight flight : schedule) {
            if (flight instanceof InternationalFlight intl) {
                countries.add(intl.getDestinationCountry());
            }
        }
        System.out.println("Активних рейсів: " + schedule.size() + ", країни: " + countries);
    }

    private static void task38() {
        Set<String> binance = new HashSet<>(List.of("BTC/USDT", "ETH/USDT", "SOL/USDT", "XRP/USDT"));
        Set<String> kraken = new HashSet<>(List.of("BTC/USDT", "ETH/USDT", "ADA/USDT"));
        Set<String> arbitrage = SetMathUtils.intersection(binance, kraken);
        System.out.println("Арбітражні пари: " + arbitrage);
        System.out.println("Ексклюзивні пари (A △ B): " + SetMathUtils.symmetricDifference(binance, kraken));
        List<TradeOrder> orders = new ArrayList<>(List.of(
                new TradeOrder("O-1", "BTC/USDT", 60000, 0.5), new TradeOrder("O-2", "SOL/USDT", 150, 20),
                new TradeOrder("O-3", "ETH/USDT", 3000, 0), new TradeOrder("O-4", "ETH/USDT", 3000, 2.0)));
        Iterator<TradeOrder> it = orders.iterator();
        double liquidity = 0;
        while (it.hasNext()) {
            TradeOrder order = it.next();
            if (!arbitrage.contains(order.getPair()) || order.getVolume() <= 0) {
                System.out.println("Видалено ордер " + order.getOrderId());
                it.remove();
            } else {
                liquidity += order.getPrice() * order.getVolume();
            }
        }
        System.out.println("Ордерів залишилось: " + orders.size() + ", ліквідність: " + f(liquidity));
    }

    private static void task39() {
        List<RpgHero> party = new ArrayList<>(List.of(new Warrior("Воїн"), new Mage("Маг"), new Ranger("Лучник")));
        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("--- Хід " + turn + " ---");
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero hero = it.next();
                boolean applied = hero.applyBuff("HASTE");
                System.out.println(hero.getName() + ": баф HASTE " + (applied ? "накладено" : "вже активний"));
                if (hero instanceof Poisonable p && p.isPoisoned()) {
                    p.tickPoison();
                }
                if (hero instanceof Regenerating r) {
                    r.healTurn();
                }
                System.out.println("  HP: " + hero.getHp());
                if (hero.getHp() <= 0) {
                    System.out.println("  💀 " + hero.getName() + " вибуває з загону");
                    it.remove();
                }
            }
        }
        System.out.println("Залишилось у загоні: " + party.size());
    }

    public static void runFinalSummary() {
        // 1. List -> Set із власними equals/hashCode
        List<ValidPoint2D> raw = List.of(new ValidPoint2D(1, 1), new ValidPoint2D(2, 2), new ValidPoint2D(1, 1), new ValidPoint2D(3, 3));
        Set<ValidPoint2D> unique = new LinkedHashSet<>(raw);
        System.out.println("1. Дедуплікація: " + raw.size() + " -> " + unique.size() + " " + unique);
        // 2. Операції над множинами
        Set<ValidPoint2D> other = new HashSet<>(List.of(new ValidPoint2D(2, 2), new ValidPoint2D(9, 9)));
        System.out.println("2. Об'єднання: " + SetMathUtils.union(unique, other).size() + ", перетин: " + SetMathUtils.intersection(unique, other));
        // 3. Iterator.remove() та власний Iterable
        List<Integer> numbers = new ArrayList<>();
        for (int value : new ArithmeticProgression(1, 1, 10)) {
            numbers.add((int) value);
        }
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            if (it.next() % 3 == 0) {
                it.remove();
            }
        }
        System.out.println("3. Без кратних 3: " + numbers);
        // 4. Поліморфізм, interface, instanceof, final
        List<AbstractShape> shapes = List.of(new Circle("C", 2), new FixedStampSquare("S", 3));
        for (AbstractShape shape : shapes) {
            String kind = (shape instanceof Scalable) ? "масштабована" : "незмінна (final)";
            System.out.println("4. " + shape.getName() + ": " + f(shape.area()) + ", " + kind);
        }
    }

    private static void task40() {
        runFinalSummary();
        System.out.println("Завдання 40: коміт та Push у GitHub (Ctrl+K без Amend, потім Ctrl+Shift+K).");
    }
}

// ===================== Допоміжні класи =====================

class SetMathUtils {
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
        Set<T> result = union(a, b);
        result.removeAll(intersection(a, b));
        return result;
    }
}

class BrokenPoint2D {
    private final int x;
    private final int y;

    BrokenPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class ValidPoint2D {
    private final int x;
    private final int y;

    ValidPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValidPoint2D other)) {
            return false;
        }
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class StudentRecord {
    private final String studentId;
    private String fullName;
    private double gpa;

    StudentRecord(String studentId, String fullName, double gpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof StudentRecord other && studentId.equals(other.studentId));
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}

class MutableTag {
    private String label;

    MutableTag(String label) {
        this.label = label;
    }

    void setLabel(String label) {
        this.label = label;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof MutableTag other && label.equals(other.label));
    }

    @Override
    public int hashCode() {
        return Objects.hash(label);
    }
}

class ServerNode implements Comparable<ServerNode> {
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;

    ServerNode(String hostName, int pingMs, double cpuLoad) {
        this.hostName = hostName;
        this.pingMs = pingMs;
        this.cpuLoad = cpuLoad;
    }

    String getHostName() {
        return hostName;
    }

    double getCpuLoad() {
        return cpuLoad;
    }

    @Override
    public int compareTo(ServerNode other) {
        int byPing = Integer.compare(pingMs, other.pingMs);
        return (byPing != 0) ? byPing : hostName.compareTo(other.hostName);
    }

    @Override
    public String toString() {
        return hostName + "(" + pingMs + " мс, CPU " + cpuLoad + ")";
    }
}

final class IntVector2D {
    private final int dx;
    private final int dy;

    IntVector2D(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    int dotProduct(IntVector2D other) {
        return dx * other.dx + dy * other.dy;
    }

    double norm() {
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof IntVector2D other && dx == other.dx && dy == other.dy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + dx + ", " + dy + ")";
    }
}

class UserSession {
    private final String token;
    private final int idleMinutes;

    UserSession(String token, int idleMinutes) {
        this.token = token;
        this.idleMinutes = idleMinutes;
    }

    int getIdleMinutes() {
        return idleMinutes;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof UserSession other && token.equals(other.token));
    }

    @Override
    public int hashCode() {
        return Objects.hash(token);
    }
}

class ArithmeticProgression implements Iterable<Double> {
    private final double first;
    private final double step;
    private final int count;

    ArithmeticProgression(double first, double step, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count має бути >= 0");
        }
        this.first = first;
        this.step = step;
        this.count = count;
    }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return first + (index++) * step;
            }
        };
    }
}

final class Song {
    private final String title;
    private final String artist;
    private final int durationSec;

    Song(String title, String artist, int durationSec) {
        this.title = title;
        this.artist = artist;
        this.durationSec = durationSec;
    }

    int getDurationSec() {
        return durationSec;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Song other && title.equals(other.title) && artist.equals(other.artist));
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist);
    }

    @Override
    public String toString() {
        return artist + " - " + title + " (" + durationSec + " с)";
    }
}

class Playlist implements Iterable<Song> {
    private final Set<Song> tracks = new LinkedHashSet<>();

    boolean addSong(Song song) {
        return tracks.add(song);
    }

    Set<Song> getTracksCopy() {
        return new LinkedHashSet<>(tracks);
    }

    int size() {
        return tracks.size();
    }

    @Override
    public Iterator<Song> iterator() {
        return getTracksCopy().iterator();
    }
}

interface Scalable {
    void scale(double factor);
}

abstract class AbstractShape {
    private final String name;

    AbstractShape(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    abstract double area();
}

class Circle extends AbstractShape implements Scalable {
    private double radius;

    Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        radius *= factor;
    }
}

class Rectangle extends AbstractShape implements Scalable {
    private double width;
    private double height;

    Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }
}

final class FixedStampSquare extends AbstractShape {
    private final double side;

    FixedStampSquare(String name, double side) {
        super(name);
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

abstract class FinancialAsset {
    private final String ticker;
    protected double investedAmount;

    FinancialAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = investedAmount;
    }

    String getTicker() {
        return ticker;
    }

    abstract double annualYieldPercent();

    final double calculateAnnualProfit() {
        return investedAmount * annualYieldPercent() / 100.0;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof FinancialAsset other && ticker.equals(other.ticker));
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker);
    }
}

class GovernmentBond extends FinancialAsset {
    private final double yield;

    GovernmentBond(String ticker, double investedAmount, double yield) {
        super(ticker, investedAmount);
        this.yield = yield;
    }

    @Override
    double annualYieldPercent() {
        return yield;
    }
}

class TechStock extends FinancialAsset {
    private final double yield;

    TechStock(String ticker, double investedAmount, double yield) {
        super(ticker, investedAmount);
        this.yield = yield;
    }

    @Override
    double annualYieldPercent() {
        return yield;
    }
}

class PrimeNumberGenerator implements Iterable<Integer> {
    private final int maxLimit;

    PrimeNumberGenerator(int maxLimit) {
        this.maxLimit = maxLimit;
    }

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= Math.sqrt(n); d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int candidate = 2;

            private void advance() {
                while (candidate <= maxLimit && !isPrime(candidate)) {
                    candidate++;
                }
            }

            @Override
            public boolean hasNext() {
                advance();
                return candidate <= maxLimit;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return candidate++;
            }
        };
    }
}

interface ElementFilter<T> {
    boolean accept(T element);
}

class FilteredIterator<T> implements Iterator<T> {
    private final Iterator<T> source;
    private final ElementFilter<T> filter;
    private T nextElement;
    private boolean ready = false;

    FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
        this.source = source;
        this.filter = filter;
    }

    private void advance() {
        while (!ready && source.hasNext()) {
            T candidate = source.next();
            if (filter.accept(candidate)) {
                nextElement = candidate;
                ready = true;
            }
        }
    }

    @Override
    public boolean hasNext() {
        advance();
        return ready;
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ready = false;
        return nextElement;
    }
}

class StudentGpa {
    private final String name;
    private final double gpa;

    StudentGpa(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return name + " (" + gpa + ")";
    }
}

final class Book {
    private final String isbn;
    private final String title;
    private final int year;

    Book(String isbn, String title, int year) {
        this.isbn = isbn;
        this.title = title;
        this.year = year;
    }

    String getTitle() {
        return title;
    }

    int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Book other && isbn.equals(other.isbn));
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return title + " (" + year + ", ISBN " + isbn + ")";
    }
}

interface Calibratable {
    void calibrate();
}

abstract class AbstractSensor {
    private final String sensorId;
    private boolean active;

    AbstractSensor(String sensorId, boolean active) {
        this.sensorId = sensorId;
        this.active = active;
    }

    String getSensorId() {
        return sensorId;
    }

    boolean isActive() {
        return active;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof AbstractSensor other && sensorId.equals(other.sensorId));
    }

    @Override
    public int hashCode() {
        return Objects.hash(sensorId);
    }
}

class TempSensor extends AbstractSensor implements Calibratable {
    TempSensor(String id, boolean active) {
        super(id, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування температурного датчика " + getSensorId());
    }
}

class MotionSensor extends AbstractSensor {
    MotionSensor(String id, boolean active) {
        super(id, active);
    }
}

class SmokeSensor extends AbstractSensor implements Calibratable {
    SmokeSensor(String id, boolean active) {
        super(id, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування датчика диму " + getSensorId());
    }
}

class SmartHomeHub implements Iterable<AbstractSensor> {
    private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

    boolean addSensor(AbstractSensor sensor) {
        return sensors.add(sensor);
    }

    int size() {
        return sensors.size();
    }

    void removeOfflineSensors() {
        Iterator<AbstractSensor> it = sensors.iterator();
        while (it.hasNext()) {
            if (!it.next().isActive()) {
                it.remove();
            }
        }
    }

    void calibrateAllSupported() {
        for (AbstractSensor sensor : this) {
            if (sensor instanceof Calibratable c) {
                c.calibrate();
            }
        }
    }

    @Override
    public Iterator<AbstractSensor> iterator() {
        return new ArrayList<>(sensors).iterator();
    }
}

final class EmailMessage {
    private final String id;
    private final String senderDomain;
    private final String subject;
    private final double spamScore;

    EmailMessage(String id, String senderDomain, String subject, double spamScore) {
        this.id = id;
        this.senderDomain = senderDomain;
        this.subject = subject;
        this.spamScore = spamScore;
    }

    String getId() {
        return id;
    }

    String getSenderDomain() {
        return senderDomain;
    }

    double getSpamScore() {
        return spamScore;
    }
}

final class Interval implements Comparable<Interval> {
    private final double start;
    private final double end;

    Interval(double start, double end) {
        if (start > end) {
            throw new IllegalArgumentException("start має бути <= end");
        }
        this.start = start;
        this.end = end;
    }

    double getStart() {
        return start;
    }

    double getEnd() {
        return end;
    }

    @Override
    public int compareTo(Interval other) {
        int byStart = Double.compare(start, other.start);
        return (byStart != 0) ? byStart : Double.compare(end, other.end);
    }

    @Override
    public String toString() {
        return "[" + start + "; " + end + "]";
    }
}

interface InternationalFlight {
    String getDestinationCountry();
}

abstract class AbstractFlight {
    private final String flightCode;
    private final int delayMinutes;

    AbstractFlight(String flightCode, int delayMinutes) {
        this.flightCode = flightCode;
        this.delayMinutes = delayMinutes;
    }

    String getFlightCode() {
        return flightCode;
    }

    int getDelayMinutes() {
        return delayMinutes;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof AbstractFlight other && flightCode.equals(other.flightCode));
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightCode);
    }
}

class DomesticFlight extends AbstractFlight {
    DomesticFlight(String code, int delay) {
        super(code, delay);
    }
}

class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
    private final String country;

    InternationalCharterFlight(String code, int delay, String country) {
        super(code, delay);
        this.country = country;
    }

    @Override
    public String getDestinationCountry() {
        return country;
    }
}

final class TradeOrder {
    private final String orderId;
    private final String pair;
    private final double price;
    private final double volume;

    TradeOrder(String orderId, String pair, double price, double volume) {
        this.orderId = orderId;
        this.pair = pair;
        this.price = price;
        this.volume = volume;
    }

    String getOrderId() {
        return orderId;
    }

    String getPair() {
        return pair;
    }

    double getPrice() {
        return price;
    }

    double getVolume() {
        return volume;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof TradeOrder other && orderId.equals(other.orderId));
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }
}

interface Poisonable {
    boolean isPoisoned();

    void tickPoison();
}

interface Regenerating {
    void healTurn();
}

abstract class RpgHero {
    private final String name;
    protected int hp;
    private final Set<String> activeBuffs = new HashSet<>();

    RpgHero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    String getName() {
        return name;
    }

    int getHp() {
        return hp;
    }

    boolean applyBuff(String buff) {
        return activeBuffs.add(buff);
    }
}

class Warrior extends RpgHero implements Regenerating {
    Warrior(String name) {
        super(name, 120);
    }

    @Override
    public void healTurn() {
        hp += 10;
    }
}

class Mage extends RpgHero implements Poisonable {
    Mage(String name) {
        super(name, 60);
    }

    @Override
    public boolean isPoisoned() {
        return true;
    }

    @Override
    public void tickPoison() {
        hp -= 25;
    }
}

class Ranger extends RpgHero implements Poisonable, Regenerating {
    Ranger(String name) {
        super(name, 80);
    }

    @Override
    public boolean isPoisoned() {
        return true;
    }

    @Override
    public void tickPoison() {
        hp -= 15;
    }

    @Override
    public void healTurn() {
        hp += 5;
    }
}