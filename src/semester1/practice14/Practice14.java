package semester1.practice14;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class Practice14 {

    private static String f(double v) {
        return String.format(Locale.US, "%.2f", v);
    }

    private static double ms(long startNano) {
        return (System.nanoTime() - startNano) / 1_000_000.0;
    }

    // ===================== Блок 1 =====================

    // Завдання 1: порядок ключів у HashMap, LinkedHashMap, TreeMap
    public static void task1() {
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] population = {2950, 720, 1010, 980, 1420, 370};

        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree = new TreeMap<>();
        for (int i = 0; i < cities.length; i++) {
            hash.put(cities[i], population[i]);
            linked.put(cities[i], population[i]);
            tree.put(cities[i], population[i]);
        }
        // HashMap: порядок визначається хеш-кодами ключів (хаотичний).
        // LinkedHashMap: порядок додавання. TreeMap: алфавітне сортування ключів.
        System.out.println("HashMap       : " + hash);
        System.out.println("LinkedHashMap : " + linked);
        System.out.println("TreeMap       : " + tree);
    }

    // Завдання 2: Map не є Collection
    public static void task2() {
        Map<String, Double> map = new LinkedHashMap<>();
        map.put("Ноутбук", 28000.0);
        map.put("Мишка", 1200.0);
        map.put("Клавіатура", 3500.0);
        map.put("Монітор", 9800.0);
        map.put("Кабель", 250.0);

        System.out.println("keySet(): " + map.keySet());
        double sum = 0;
        for (double price : map.values()) {
            sum += price;
        }
        System.out.println("Сумарна вартість (values()): " + f(sum));

        String bestName = null;
        double bestPrice = -1;
        for (Map.Entry<String, Double> e : map.entrySet()) {
            if (e.getValue() > bestPrice) {
                bestPrice = e.getValue();
                bestName = e.getKey();
            }
        }
        System.out.println("Найдорожчий (entrySet()): " + bestName + " - " + f(bestPrice));

        System.out.println("map instanceof Map: " + (map instanceof Map));
        Object obj = map;
        System.out.println("map instanceof Collection: " + (obj instanceof Collection));
        // Collection<String> c = map; // ПОМИЛКА КОМПІЛЯЦІЇ: Map не є Collection
    }

    // Завдання 3: LinkedHashMap accessOrder = true
    public static void task3() {
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("home", "Головна");
        accessMap.put("catalog", "Каталог");
        accessMap.put("cart", "Кошик");
        accessMap.put("profile", "Профіль");
        System.out.println("Початковий порядок: " + accessMap.keySet());
        accessMap.get("home");
        accessMap.get("catalog");
        System.out.println("Після get(home), get(catalog): " + accessMap.keySet());
        System.out.println("Найстаріший тепер: " + accessMap.keySet().iterator().next());
    }

    // Завдання 4: мінімальний LRU-кеш
    public static void task4() {
        Map<Integer, String> cache = new LinkedHashMap<Integer, String>(4, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "one");
        cache.put(2, "two");
        cache.put(3, "three");
        cache.get(1);
        System.out.println("Перед додаванням 4: " + cache);
        cache.put(4, "four");
        System.out.println("Після додавання 4 (витіснено ключ 2): " + cache);
    }

    // Завдання 5: навігація TreeMap
    public static void task5() {
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1995, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");

        System.out.println("firstKey(): " + timeline.firstKey() + ", lastKey(): " + timeline.lastKey());
        System.out.println("floorKey(2015): " + timeline.floorKey(2015));
        System.out.println("ceilingKey(2015): " + timeline.ceilingKey(2015));
        System.out.println("subMap(2004..2021): " + timeline.subMap(2004, true, 2021, true));
    }

    // Завдання 6: TreeMap із компараторами
    public static void task6() {
        TreeMap<Integer, String> leaders = new TreeMap<>(Collections.reverseOrder());
        leaders.put(2480, "PixelQueen");
        leaders.put(2100, "NovaStar");
        leaders.put(1960, "IronByte");
        leaders.put(1450, "CyberWolf");
        leaders.put(1290, "ShadowFox");
        System.out.println("Таблиця лідерів: " + leaders);
        System.out.println("subMap(2000..1500): " + leaders.subMap(2000, true, 1500, true));

        TreeMap<String, Integer> byLength = new TreeMap<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        byLength.put("banana", 1);
        byLength.put("fig", 2);
        byLength.put("apple", 3);
        byLength.put("kiwi", 4);
        byLength.put("pear", 5);
        System.out.println("Сортування за довжиною, потім за алфавітом: " + byLength);
    }

    // Завдання 7: сучасні методи Map
    public static void task7() {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Олег", 80);
        scores.put("Анна", 92);
        scores.put("Ірина", 71);
        scores.put("Максим", 96);

        System.out.println("Анна: " + scores.getOrDefault("Анна", 0));
        System.out.println("Тарас (немає): " + scores.getOrDefault("Тарас", 0));

        scores.putIfAbsent("Резерв", 50);
        System.out.println("Після putIfAbsent: " + scores);

        Map<String, List<Integer>> grades = new HashMap<>();
        grades.computeIfAbsent("Олег", k -> new ArrayList<>()).add(90);
        grades.computeIfAbsent("Олег", k -> new ArrayList<>()).add(85);
        grades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(100);
        System.out.println("Списки оцінок: " + grades);

        scores.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println("Після бонусу +5 (макс. 100): " + scores);
    }

    // Завдання 8: headMap, tailMap, descendingMap
    public static void task8() {
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Старт");
        tariffs.put(149.0, "Базовий");
        tariffs.put(249.0, "Оптимальний");
        tariffs.put(399.0, "Преміум");
        tariffs.put(599.0, "Бізнес");
        tariffs.put(899.0, "Ультра");

        System.out.println("headMap(<300): " + tariffs.headMap(300.0, false));
        System.out.println("tailMap(>=399): " + tariffs.tailMap(399.0, true));

        NavigableMap<Double, String> desc = tariffs.descendingMap();
        System.out.println("descendingMap(): " + desc);
        desc.put(1299.0, "VIP");
        System.out.println("Після desc.put(1299.0) оригінал містить 1299.0: " + tariffs.containsKey(1299.0));
    }

    // ===================== Блок 2 =====================

    enum OrderStatus { NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED }

    // Завдання 9: EnumMap статусів
    public static void task9() {
        EnumMap<OrderStatus, Integer> stats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus s : OrderStatus.values()) {
            stats.put(s, 0);
        }
        OrderStatus[] orders = {OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.NEW, OrderStatus.DELIVERED,
                OrderStatus.CANCELLED, OrderStatus.PROCESSING, OrderStatus.DELIVERED, OrderStatus.DELIVERED,
                OrderStatus.SHIPPED, OrderStatus.NEW};
        for (OrderStatus s : orders) {
            stats.put(s, stats.get(s) + 1);
        }
        for (Map.Entry<OrderStatus, Integer> e : stats.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }
    }

    // Завдання 10: EnumMap<DayOfWeek, ArrayList<String>>
    public static void task10() {
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Java");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Алгоритми");
        schedule.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Бази даних");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Англійська");
        System.out.println("Розклад (хронологічний порядок): " + schedule);
    }

    private static String tryNull(Runnable r) {
        try {
            r.run();
            return "дозволено";
        } catch (NullPointerException e) {
            return "NullPointerException";
        }
    }

    // Завдання 11: правила null
    public static void testNullSupport() {
        HashMap<String, String> hm = new HashMap<>();
        TreeMap<String, String> tm = new TreeMap<>();
        EnumMap<OrderStatus, String> em = new EnumMap<>(OrderStatus.class);
        ConcurrentHashMap<String, String> chm = new ConcurrentHashMap<>();

        System.out.println(String.format("%-18s | %-20s | %-20s", "Реалізація", "null-ключ", "null-значення"));
        System.out.println(String.format("%-18s | %-20s | %-20s", "HashMap",
                tryNull(() -> hm.put(null, "x")), tryNull(() -> hm.put("a", null))));
        System.out.println(String.format("%-18s | %-20s | %-20s", "TreeMap",
                tryNull(() -> tm.put(null, "x")), tryNull(() -> tm.put("a", null))));
        System.out.println(String.format("%-18s | %-20s | %-20s", "EnumMap",
                tryNull(() -> em.put(null, "x")), tryNull(() -> em.put(OrderStatus.NEW, null))));
        System.out.println(String.format("%-18s | %-20s | %-20s", "ConcurrentHashMap",
                tryNull(() -> chm.put(null, "x")), tryNull(() -> chm.put("a", null))));
    }

    public static void task11() {
        testNullSupport();
    }

    // Завдання 12: ConcurrentHashMap
    public static void task12() {
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        wordFreq.putIfAbsent("kotlin", 1);
        wordFreq.putIfAbsent("kotlin", 99);
        System.out.println("kotlin після двох putIfAbsent: " + wordFreq.get("kotlin") + " (не перезаписано)");

        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};
        for (String t : tags) {
            wordFreq.merge(t, 1, Integer::sum);
        }
        System.out.println("Після merge: " + wordFreq);

        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Після compute(java, v*10): java = " + wordFreq.get("java"));
    }

    // Завдання 13: Properties, IdentityHashMap, WeakHashMap
    public static void task13() {
        Properties props = new Properties();
        props.setProperty("db.host", "localhost");
        props.setProperty("db.port", "5432");
        props.setProperty("app.mode", "dev");
        System.out.println("db.host = " + props.getProperty("db.host"));
        System.out.println("db.user = " + props.getProperty("db.user", "admin") + " (значення за замовчуванням)");

        HashMap<String, String> hm = new HashMap<>();
        IdentityHashMap<String, String> ihm = new IdentityHashMap<>();
        String k1 = new String("KEY");
        String k2 = new String("KEY");
        hm.put(k1, "A");
        hm.put(k2, "B");
        ihm.put(k1, "A");
        ihm.put(k2, "B");
        System.out.println("HashMap розмір: " + hm.size() + " (equals), IdentityHashMap розмір: " + ihm.size() + " (==)");

        // WeakHashMap: ключ new String("temp") не має сильних посилань і може бути видалений GC,
        // а літерал "temp" лежить у String Pool і завжди має сильне посилання - його GC не прибере.
        WeakHashMap<String, String> weak = new WeakHashMap<>();
        weak.put(new String("temp"), "прибере GC");
        weak.put("literal", "залишиться (String Pool)");
        System.out.println("WeakHashMap до GC: " + weak.size());
        System.gc();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("WeakHashMap після GC: " + weak.size() + " (результат залежить від JVM)");
    }

    // Завдання 14: Hashtable vs ConcurrentHashMap
    public static void task14() {
        Hashtable<String, Integer> ht = new Hashtable<>();
        ConcurrentHashMap<String, Integer> chm = new ConcurrentHashMap<>();
        System.out.println("Hashtable null-ключ: " + tryNull(() -> ht.put(null, 1)));
        System.out.println("Hashtable null-значення: " + tryNull(() -> ht.put("a", null)));
        System.out.println("ConcurrentHashMap null-ключ: " + tryNull(() -> chm.put(null, 1)));
        System.out.println("ConcurrentHashMap null-значення: " + tryNull(() -> chm.put("a", null)));

        long t0 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            ht.put("k" + i, i);
            ht.get("k" + i);
        }
        double htTime = ms(t0);
        t0 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            chm.put("k" + i, i);
            chm.get("k" + i);
        }
        double chmTime = ms(t0);
        System.out.println("Hashtable: " + f(htTime) + " мс | ConcurrentHashMap: " + f(chmTime) + " мс");
        // Hashtable блокує весь об'єкт на кожному методі (synchronized), а ConcurrentHashMap
        // використовує CAS і блокування окремих бакетів, тому масштабується на багатьох потоках.
    }

    // Завдання 15: багатопотоковий підрахунок
    public static void task15() {
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[4];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10_000; j++) {
                    endpointHits.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("/api/orders = " + endpointHits.get("/api/orders") + " (очікується 40000)");
    }

    static class MutableKey {
        private String code;

        MutableKey(String code) {
            this.code = code;
        }

        void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof MutableKey && ((MutableKey) o).code.equals(code);
        }

        @Override
        public int hashCode() {
            return code.hashCode();
        }
    }

    record ImmutableKey(String code) { }

    // Завдання 16: змінний ключ
    public static void task16() {
        HashMap<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        map.put(key, "значення");
        System.out.println("До зміни ключа: " + map.get(key));
        key.setCode("B2");
        System.out.println("Після setCode(\"B2\"): " + map.get(key) + " (запис \"загубився\" у старому бакеті)");

        HashMap<ImmutableKey, String> safe = new HashMap<>();
        ImmutableKey rk = new ImmutableKey("A1");
        safe.put(rk, "значення");
        System.out.println("record як ключ: " + safe.get(new ImmutableKey("A1")) + " (ключ незмінний)");
    }

    // ===================== Блок 3 =====================

    static class Repository<K, V> {
        private final Map<K, V> storage = new LinkedHashMap<>();

        public void save(K id, V entity) {
            if (id != null && entity != null) {
                storage.put(id, entity);
            }
        }

        public V findById(K id) {
            return storage.get(id);
        }

        public boolean deleteById(K id) {
            return storage.remove(id) != null;
        }

        public Map<K, V> findAllSnapshot() {
            return new LinkedHashMap<>(storage);
        }
    }

    // Завдання 17: Repository<K, V>
    public static void task17() {
        Repository<Integer, String> students = new Repository<>();
        students.save(1, "Іваненко");
        students.save(2, "Петренко");
        students.save(null, "Ігнорується");
        System.out.println("findById(2): " + students.findById(2));
        System.out.println("deleteById(1): " + students.deleteById(1));
        Map<Integer, String> snap = students.findAllSnapshot();
        snap.clear();
        System.out.println("Копія очищена, у репозиторії: " + students.findAllSnapshot());

        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.2);
        rates.save("EUR", 44.8);
        System.out.println("Курси: " + rates.findAllSnapshot());
    }

    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> e : source.entrySet()) {
            result.computeIfAbsent(e.getValue(), v -> new ArrayList<>()).add(e.getKey());
        }
        return result;
    }

    // Завдання 18
    public static void task18() {
        Map<String, String> groups = new LinkedHashMap<>();
        groups.put("Анна", "ІПЗ-11");
        groups.put("Богдан", "ІПЗ-12");
        groups.put("Віра", "ІПЗ-11");
        groups.put("Денис", "ІПЗ-12");
        System.out.println("Вихідна: " + groups);
        System.out.println("Інвертована: " + invertMap(groups));
    }

    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K max = null;
        for (K k : map.keySet()) {
            if (max == null || k.compareTo(max) > 0) {
                max = k;
            }
        }
        return max;
    }

    // Завдання 19
    public static void task19() {
        Map<String, Integer> strMap = new HashMap<>();
        strMap.put("pear", 3);
        strMap.put("apple", 1);
        strMap.put("zebra", 9);
        strMap.put("mango", 5);
        System.out.println("sortByKey(String): " + sortByKey(strMap));
        System.out.println("findMaxKey(String): " + findMaxKey(strMap));

        Map<Integer, String> intMap = new HashMap<>();
        intMap.put(42, "a");
        intMap.put(7, "b");
        intMap.put(100, "c");
        System.out.println("sortByKey(Integer): " + sortByKey(intMap));
        System.out.println("findMaxKey(Integer): " + findMaxKey(intMap));
    }

    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0;
        for (V v : map.values()) {
            sum += v.doubleValue();
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double best = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> e : map.entrySet()) {
            if (e.getValue().doubleValue() > best) {
                best = e.getValue().doubleValue();
                bestKey = e.getKey();
            }
        }
        return bestKey;
    }

    // Завдання 20
    public static void task20() {
        Map<String, Integer> sales = new HashMap<>();
        sales.put("Ноутбук", 12);
        sales.put("Мишка", 40);
        sales.put("Монітор", 7);
        System.out.println("Сума продажів: " + sumValues(sales) + ", лідер: " + findKeyWithMaxValue(sales));

        Map<Integer, Double> tx = new HashMap<>();
        tx.put(1, 250.5);
        tx.put(2, 1200.0);
        tx.put(3, 99.99);
        System.out.println("Сума транзакцій: " + f(sumValues(tx)) + ", найбільша: #" + findKeyWithMaxValue(tx));
    }

    static class FrequencyCounter<T> {
        private final Map<T, Integer> counts = new HashMap<>();

        public void record(T item) {
            counts.merge(item, 1, Integer::sum);
        }

        public int getCount(T item) {
            return counts.getOrDefault(item, 0);
        }

        public T getMostFrequent() {
            T best = null;
            int max = 0;
            for (Map.Entry<T, Integer> e : counts.entrySet()) {
                if (e.getValue() > max) {
                    max = e.getValue();
                    best = e.getKey();
                }
            }
            return best;
        }

        public Map<T, Integer> asMapCopy() {
            return new HashMap<>(counts);
        }

        public static <T extends Comparable<T>> TreeMap<T, Integer> toSorted(FrequencyCounter<T> fc) {
            return new TreeMap<>(fc.counts);
        }
    }

    // Завдання 21
    public static void task21() {
        FrequencyCounter<String> words = new FrequencyCounter<>();
        for (String w : "java map java generics map java".split(" ")) {
            words.record(w);
        }
        System.out.println("java: " + words.getCount("java") + ", найчастіше: " + words.getMostFrequent());
        System.out.println("Відсортовано: " + FrequencyCounter.toSorted(words));

        FrequencyCounter<Character> chars = new FrequencyCounter<>();
        for (char c : "hello world".toCharArray()) {
            if (c != ' ') {
                chars.record(c);
            }
        }
        System.out.println("'l': " + chars.getCount('l') + ", найчастіше: " + chars.getMostFrequent());
    }

    public static void printNumericMap(Map<?, ? extends Number> map) {
        for (Map.Entry<?, ? extends Number> e : map.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue().doubleValue());
        }
    }

    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> e : source.entrySet()) {
            target.put(e.getKey(), e.getValue());
        }
    }

    // Завдання 22: wildcards
    public static void task22() {
        Map<String, Integer> a = new LinkedHashMap<>();
        a.put("x", 1);
        a.put("y", 2);
        Map<Integer, Double> b = new LinkedHashMap<>();
        b.put(1, 1.5);
        Map<DayOfWeek, Long> c = new EnumMap<>(DayOfWeek.class);
        c.put(DayOfWeek.MONDAY, 10L);

        printNumericMap(a);
        printNumericMap(b);
        printNumericMap(c);

        Map<Object, Number> target = new LinkedHashMap<>();
        Practice14.<String, Integer>copyEntries(a, target);
        System.out.println("Map<String,Integer> скопійовано в Map<Object,Number>: " + target);
    }

    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> e : second.entrySet()) {
            result.merge(e.getKey(), e.getValue(), resolver);
        }
        return result;
    }

    // Завдання 23
    public static void task23() {
        Map<String, Integer> m1 = new LinkedHashMap<>();
        m1.put("A", 1);
        m1.put("B", 2);
        Map<String, Integer> m2 = new LinkedHashMap<>();
        m2.put("B", 10);
        m2.put("C", 3);
        System.out.println("Сума при конфлікті: " + mergeMaps(m1, m2, Integer::sum));

        Map<String, String> s1 = new LinkedHashMap<>();
        s1.put("k1", "a");
        s1.put("k2", "b");
        Map<String, String> s2 = new LinkedHashMap<>();
        s2.put("k2", "c");
        s2.put("k3", "d");
        System.out.println("Об'єднання рядків: " + mergeMaps(s1, s2, (x, y) -> x + ", " + y));
    }

    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> e : source.entrySet()) {
            if (condition.test(e)) {
                result.put(e.getKey(), e.getValue());
            }
        }
        return result;
    }

    // Завдання 24
    public static void task24() {
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Ноутбук", 28000.0);
        prices.put("Мишка", 450.0);
        prices.put("Монітор", 9800.0);
        prices.put("Кабель", 250.0);
        System.out.println("Дорожчі за 500: " + filterMap(prices, e -> e.getValue() > 500.0));
        System.out.println("Вихідна не змінилась: " + prices.size() + " записи");

        Map<Integer, String> nums = new LinkedHashMap<>();
        for (int i = 1; i <= 6; i++) {
            nums.put(i, "n" + i);
        }
        System.out.println("Парні ключі: " + filterMap(nums, e -> e.getKey() % 2 == 0));
    }

    // ===================== Блок 4 =====================

    static long opsCounter;

    static int[] twoSumNaive(int[] nums, int target) {
        opsCounter = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                opsCounter++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    static int[] twoSumFast(int[] nums, int target) {
        opsCounter = 0;
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            opsCounter++;
            Integer idx = seen.get(target - nums[i]);
            if (idx != null) {
                return new int[]{idx, i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    // Завдання 25: Two Sum
    public static void task25() {
        int n = 5000;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i;
        }
        int target = (n - 2) + (n - 1);

        long t0 = System.nanoTime();
        int[] r1 = twoSumNaive(nums, target);
        double t1 = ms(t0);
        long ops1 = opsCounter;
        t0 = System.nanoTime();
        int[] r2 = twoSumFast(nums, target);
        double t2 = ms(t0);
        long ops2 = opsCounter;

        System.out.println("Наївний O(n^2): " + Arrays.toString(r1) + ", операцій: " + ops1 + ", " + f(t1) + " мс");
        System.out.println("HashMap  O(n):  " + Arrays.toString(r2) + ", операцій: " + ops2 + ", " + f(t2) + " мс");
    }

    // Завдання 26: ArrayList.contains vs HashMap.containsKey
    public static void task26() {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            list.add(i);
            map.put(i, true);
        }
        int found1 = 0, found2 = 0;
        long t0 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            if (list.contains(30_000 + i * 3)) {
                found1++;
            }
        }
        double tList = ms(t0);
        t0 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            if (map.containsKey(30_000 + i * 3)) {
                found2++;
            }
        }
        double tMap = ms(t0);
        System.out.println("ArrayList.contains: " + f(tList) + " мс (знайдено " + found1 + ") - O(m*n)");
        System.out.println("HashMap.containsKey: " + f(tMap) + " мс (знайдено " + found2 + ") - O(m)");
        System.out.println("Прискорення: у ~" + f(tList / Math.max(tMap, 0.001)) + " раза");
    }

    // Завдання 27: перетин двох масивів
    public static void task27() {
        ArrayList<Integer> pool = new ArrayList<>();
        for (int i = 0; i < 40_000; i++) {
            pool.add(i);
        }
        Collections.shuffle(pool, new Random(1));
        int[] a = new int[20_000];
        for (int i = 0; i < a.length; i++) {
            a[i] = pool.get(i);
        }
        Collections.shuffle(pool, new Random(2));
        int[] b = new int[20_000];
        for (int i = 0; i < b.length; i++) {
            b[i] = pool.get(i);
        }

        long t0 = System.nanoTime();
        int naive = 0;
        for (int x : a) {
            for (int y : b) {
                if (x == y) {
                    naive++;
                    break;
                }
            }
        }
        double tNaive = ms(t0);

        t0 = System.nanoTime();
        HashSet<Integer> set = new HashSet<>();
        for (int y : b) {
            set.add(y);
        }
        int fast = 0;
        for (int x : a) {
            if (set.contains(x)) {
                fast++;
            }
        }
        double tFast = ms(t0);
        System.out.println("Наївний O(n*m): збігів " + naive + ", " + f(tNaive) + " мс");
        System.out.println("HashSet O(n+m): збігів " + fast + ", " + f(tFast) + " мс");
        System.out.println("Результати збігаються: " + (naive == fast));
    }

    // Завдання 28: HashMap vs TreeMap
    public static void task28() {
        ArrayList<Integer> keys = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            keys.add(i);
        }
        Collections.shuffle(keys, new Random(7));

        Map<Integer, Integer> hm = new HashMap<>();
        Map<Integer, Integer> tm = new TreeMap<>();
        long t0 = System.nanoTime();
        for (int k : keys) {
            hm.put(k, k);
        }
        double hmPut = ms(t0);
        t0 = System.nanoTime();
        for (int k : keys) {
            hm.get(k);
        }
        double hmGet = ms(t0);
        t0 = System.nanoTime();
        for (int k : keys) {
            tm.put(k, k);
        }
        double tmPut = ms(t0);
        t0 = System.nanoTime();
        for (int k : keys) {
            tm.get(k);
        }
        double tmGet = ms(t0);
        System.out.println("HashMap: put " + f(hmPut) + " мс, get " + f(hmGet) + " мс (O(1))");
        System.out.println("TreeMap: put " + f(tmPut) + " мс, get " + f(tmGet) + " мс (O(log n))");
        // HashMap швидший на точковому пошуку, але TreeMap одразу тримає ключі відсортованими
        // і дає діапазони (subMap) за O(log n) без повного сортування O(n log n).
    }

    // Завдання 29: анаграми
    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : a.toLowerCase().toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (char c : b.toLowerCase().toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) - 1);
        }
        for (int v : counts.values()) {
            if (v != 0) {
                return false;
            }
        }
        return true;
    }

    public static void task29() {
        String[][] pairs = {{"listen", "silent"}, {"літо", "тіло"}, {"hello", "world"}, {"Java", "avaj"}};
        for (String[] p : pairs) {
            System.out.println("(" + p[0] + ", " + p[1] + ") -> " + areAnagrams(p[0], p[1]));
        }
    }

    static long fibCalls;

    static long fibNaive(int n) {
        fibCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    static long fibMemo(int n, Map<Integer, Long> cache) {
        fibCalls++;
        if (n <= 1) {
            return n;
        }
        Long cached = cache.get(n);
        if (cached != null) {
            return cached;
        }
        long result = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    // Завдання 30: O(2^n) vs мемоїзація
    public static void task30() {
        fibCalls = 0;
        long t0 = System.nanoTime();
        long r1 = fibNaive(35);
        double t1 = ms(t0);
        long calls1 = fibCalls;

        fibCalls = 0;
        t0 = System.nanoTime();
        long r2 = fibMemo(35, new HashMap<>());
        double t2 = ms(t0);
        long calls2 = fibCalls;

        System.out.println("fibNaive(35) = " + r1 + ", викликів: " + calls1 + ", " + f(t1) + " мс");
        System.out.println("fibMemo(35)  = " + r2 + ", викликів: " + calls2 + ", " + f(t2) + " мс");
    }

    // Завдання 31: перший неповторюваний символ
    public static Character findFirstUniqueChar(String text) {
        LinkedHashMap<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (Map.Entry<Character, Integer> e : counts.entrySet()) {
            if (e.getValue() == 1) {
                return e.getKey();
            }
        }
        return null;
    }

    public static void task31() {
        String[] tests = {"abacabad", "swiss", "aabb"};
        for (String t : tests) {
            System.out.println("\"" + t + "\" -> " + findFirstUniqueChar(t));
        }
    }

    // Завдання 32: containsValue та бінарний пошук
    public static void task32() {
        HashMap<Integer, String> map = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            map.put(i, "VAL-" + i);
        }
        long t0 = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map.containsKey(49_999 - i);
        }
        double tKey = ms(t0);
        t0 = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map.containsValue("VAL-" + (49_999 - i));
        }
        double tValue = ms(t0);
        System.out.println("1000 x containsKey: " + f(tKey) + " мс (O(1))");
        System.out.println("1000 x containsValue: " + f(tValue) + " мс (O(n))");

        int[] arr = new int[1_000_000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        int target = 999_999;
        long linearSteps = 0;
        for (int x : arr) {
            linearSteps++;
            if (x == target) {
                break;
            }
        }
        long binarySteps = 0;
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            binarySteps++;
            int mid = (lo + hi) >>> 1;
            if (arr[mid] == target) {
                break;
            } else if (arr[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        System.out.println("Лінійний пошук: " + linearSteps + " кроків | бінарний: " + binarySteps
                + " кроків | Arrays.binarySearch -> індекс " + Arrays.binarySearch(arr, target));
    }

    // ===================== Блок 5 =====================

    // Завдання 33: зворотний індекс
    static final Map<String, Set<Integer>> invertedIndex = new HashMap<>();

    public static Set<Integer> searchWord(String word) {
        return new TreeSet<>(invertedIndex.getOrDefault(word.toLowerCase(), Collections.<Integer>emptySet()));
    }

    public static void task33() {
        Map<Integer, String> docs = new LinkedHashMap<>();
        docs.put(1, "Java is a language");
        docs.put(2, "Map is a data structure in Java");
        docs.put(3, "HashMap is fast");
        docs.put(4, "TreeMap keeps keys sorted");

        invertedIndex.clear();
        for (Map.Entry<Integer, String> d : docs.entrySet()) {
            for (String w : d.getValue().toLowerCase().split("[^\\p{L}]+")) {
                if (!w.isEmpty()) {
                    invertedIndex.computeIfAbsent(w, k -> new TreeSet<>()).add(d.getKey());
                }
            }
        }
        System.out.println("java -> " + searchWord("java"));
        System.out.println("is -> " + searchWord("is"));
        System.out.println("hashmap -> " + searchWord("HashMap"));
        System.out.println("python -> " + searchWord("python"));
    }

    static class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1L;
        private final int maxCapacity;
        private int hits = 0;
        private int misses = 0;

        SimpleLruCache(int maxCapacity) {
            super(maxCapacity, 0.75f, true);
            this.maxCapacity = maxCapacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxCapacity;
        }

        public V fetch(K key) {
            V value = super.get(key);
            if (value != null) {
                hits++;
            } else {
                misses++;
            }
            return value;
        }

        public double getHitRate() {
            return (hits + misses == 0) ? 0.0 : hits * 100.0 / (hits + misses);
        }

        public int getHits() {
            return hits;
        }

        public int getMisses() {
            return misses;
        }
    }

    // Завдання 34
    public static void task34() {
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        cache.put("A", "data A");
        cache.put("B", "data B");
        cache.put("C", "data C");
        String[] requests = {"A", "D", "B", "A", "E", "C"};
        for (String r : requests) {
            String v = cache.fetch(r);
            System.out.println("fetch(" + r + ") -> " + (v == null ? "MISS" : "HIT") + " | ключі: " + cache.keySet());
            if (v == null) {
                cache.put(r, "data " + r);
            }
        }
        System.out.println("Hits: " + cache.getHits() + ", Misses: " + cache.getMisses()
                + ", Hit Rate: " + f(cache.getHitRate()) + "%");
    }

    enum Department { ENGINEERING, DESIGN, MARKETING }

    // Завдання 35
    public static void task35() {
        EnumMap<Department, TreeMap<String, Double>> staff = new EnumMap<>(Department.class);
        for (Department d : Department.values()) {
            staff.put(d, new TreeMap<>());
        }
        staff.get(Department.ENGINEERING).put("Шевченко", 85000.0);
        staff.get(Department.ENGINEERING).put("Бондаренко", 92000.0);
        staff.get(Department.DESIGN).put("Мельник", 60000.0);
        staff.get(Department.DESIGN).put("Ткаченко", 64000.0);
        staff.get(Department.MARKETING).put("Коваль", 55000.0);
        staff.get(Department.MARKETING).put("Олійник", 58000.0);

        double company = 0;
        for (Map.Entry<Department, TreeMap<String, Double>> e : staff.entrySet()) {
            double fund = 0;
            for (double s : e.getValue().values()) {
                fund += s;
            }
            company += fund;
            System.out.println(e.getKey() + ": " + e.getValue() + " | фонд: " + f(fund));
        }
        System.out.println("Загальний бюджет компанії: " + f(company));
    }

    // Завдання 36: безпечна фільтрація через Iterator
    public static void task36() {
        LinkedHashMap<String, Integer> sessions = new LinkedHashMap<>();
        sessions.put("tok-1", 5);
        sessions.put("tok-2", 45);
        sessions.put("tok-3", 12);
        sessions.put("tok-4", 90);
        sessions.put("tok-5", 31);
        sessions.put("tok-6", 2);

        LinkedHashMap<String, Integer> bad = new LinkedHashMap<>(sessions);
        try {
            for (String k : bad.keySet()) {
                if (bad.get(k) > 30) {
                    bad.remove(k);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("💥 ConcurrentModificationException: remove() у for-each ламає обхід!");
        }

        Iterator<Map.Entry<String, Integer>> it = sessions.entrySet().iterator();
        int removed = 0;
        while (it.hasNext()) {
            if (it.next().getValue() > 30) {
                it.remove();
                removed++;
            }
        }
        System.out.println("✅ Видалено прострочених сесій через Iterator: " + removed + " | залишилось: " + sessions);
    }

    // Завдання 37: HashMap + TreeMap
    public static void task37() {
        HashMap<String, Double> productPrices = new HashMap<>();
        TreeMap<Double, List<String>> priceIndex = new TreeMap<>();
        String[] skus = {"SKU-1", "SKU-2", "SKU-3", "SKU-4", "SKU-5", "SKU-6"};
        double[] prices = {350.0, 800.0, 1200.0, 800.0, 2500.0, 1499.0};
        for (int i = 0; i < skus.length; i++) {
            productPrices.put(skus[i], prices[i]);
            priceIndex.computeIfAbsent(prices[i], p -> new ArrayList<>()).add(skus[i]);
        }
        System.out.println("Ціна SKU-3 (O(1)): " + productPrices.get("SKU-3"));
        System.out.println("Діапазон 500..1500 (O(log n)): " + priceIndex.subMap(500.0, true, 1500.0, true));
    }

    // Завдання 38: групування анаграм
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(w);
        }
        return groups;
    }

    public static void task38() {
        Map<String, List<String>> groups = groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab"));
        for (Map.Entry<String, List<String>> e : groups.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        System.out.println("Складність: O(n * k log k), де k - максимальна довжина слова");
    }

    enum Environment { DEV, STAGE, PROD }

    static class ConfigHub {
        private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs = new EnumMap<>(Environment.class);

        ConfigHub() {
            for (Environment e : Environment.values()) {
                configs.put(e, new ConcurrentHashMap<>());
            }
        }

        public void setConfig(Environment env, String key, String value) {
            if (env == null || key == null || value == null) {
                return;
            }
            configs.get(env).put(key, value);
        }

        public String getConfig(Environment env, String key, String fallback) {
            if (env == null || key == null) {
                return fallback;
            }
            return configs.get(env).getOrDefault(key, fallback);
        }

        public Properties exportAsProperties(Environment env) {
            Properties p = new Properties();
            p.putAll(configs.get(env));
            return p;
        }
    }

    // Завдання 39
    public static void task39() {
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.host", "localhost");
        hub.setConfig(Environment.STAGE, "db.host", "stage.db.local");
        hub.setConfig(Environment.PROD, "db.host", "prod.db.internal");
        hub.setConfig(Environment.DEV, "debug", "true");
        hub.setConfig(Environment.DEV, null, "ignored");

        for (Environment e : Environment.values()) {
            System.out.println(e + ": db.host = " + hub.getConfig(e, "db.host", "?")
                    + ", debug = " + hub.getConfig(e, "debug", "false"));
        }
        Properties dev = hub.exportAsProperties(Environment.DEV);
        dev.setProperty("hacked", "yes");
        System.out.println("Ізоляція: у PROD є ключ hacked? "
                + (hub.getConfig(Environment.PROD, "hacked", null) != null));
        System.out.println("Експортована копія DEV: " + new TreeMap<Object, Object>(dev));
    }

    // Завдання 40
    public static void task40() {
        System.out.println("Усі завдання викликаються з меню Practice14.main.");
        System.out.println("Перевірте збірку: Build -> Build Project (або mvn clean test-compile).");
        System.out.println("Потім: Ctrl+K (Commit) -> Ctrl+Shift+K (Push) на гілку main.");
    }

    // ===================== Меню =====================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nВведіть номер завдання (1-40, 0 — вихід): ");
            if (!sc.hasNextInt()) {
                System.out.println("Потрібно ціле число!");
                sc.next();
                continue;
            }
            int n = sc.nextInt();
            if (n == 0) {
                System.out.println("До побачення!");
                break;
            }
            System.out.println("--- Завдання " + n + " ---");
            switch (n) {
                case 1: task1(); break;
                case 2: task2(); break;
                case 3: task3(); break;
                case 4: task4(); break;
                case 5: task5(); break;
                case 6: task6(); break;
                case 7: task7(); break;
                case 8: task8(); break;
                case 9: task9(); break;
                case 10: task10(); break;
                case 11: task11(); break;
                case 12: task12(); break;
                case 13: task13(); break;
                case 14: task14(); break;
                case 15: task15(); break;
                case 16: task16(); break;
                case 17: task17(); break;
                case 18: task18(); break;
                case 19: task19(); break;
                case 20: task20(); break;
                case 21: task21(); break;
                case 22: task22(); break;
                case 23: task23(); break;
                case 24: task24(); break;
                case 25: task25(); break;
                case 26: task26(); break;
                case 27: task27(); break;
                case 28: task28(); break;
                case 29: task29(); break;
                case 30: task30(); break;
                case 31: task31(); break;
                case 32: task32(); break;
                case 33: task33(); break;
                case 34: task34(); break;
                case 35: task35(); break;
                case 36: task36(); break;
                case 37: task37(); break;
                case 38: task38(); break;
                case 39: task39(); break;
                case 40: task40(); break;
                default: System.out.println("Завдання з таким номером немає (1-40).");
            }
        }
    }
}