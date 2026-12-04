package semester1.practice13;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

public class Practice13 {

    private static String f(double v) {
        return String.format(Locale.US, "%.2f", v);
    }

    // ===================== Блок 1 =====================

    // Завдання 1: Телефонна книга
    public static void task1() {
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380634445566");

        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        String taras = phoneBook.get("Тарас");
        System.out.println("Номер Тараса: " + taras + (taras == null ? " (контакту немає)" : ""));

        phoneBook.put("Олег", "+380509998877");
        System.out.println("Оновлено номер Олега: " + phoneBook.get("Олег"));

        String removed = phoneBook.remove("Максим");
        System.out.println("Видалено Максима, його номер був: " + removed);

        System.out.println("Розмір мапи: " + phoneBook.size());
        System.out.println("Вміст: " + phoneBook);
    }

    // Завдання 2: getOrDefault, containsKey, containsValue
    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("⚠️ Валюти " + currency + " немає в довіднику!");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    public static void task2() {
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println("100 USD = " + f(convertToUah(currencyRates, "USD", 100)) + " грн");
        System.out.println("50 EUR = " + f(convertToUah(currencyRates, "EUR", 50)) + " грн");
        System.out.println("10 PLN = " + f(convertToUah(currencyRates, "PLN", 10)) + " грн");

        System.out.println("getOrDefault(\"PLN\", 0.0) = " + currencyRates.getOrDefault("PLN", 0.0));
        System.out.println("containsValue(44.8) = " + currencyRates.containsValue(44.8));
    }

    // Завдання 3: put / putIfAbsent / replace
    public static void task3() {
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");

        System.out.println("putIfAbsent(\"theme\", \"light\") -> " + settings.putIfAbsent("theme", "light"));
        System.out.println("putIfAbsent(\"fontSize\", \"14\") -> " + settings.putIfAbsent("fontSize", "14"));
        System.out.println("Стан мапи: " + settings);

        System.out.println("replace(\"lang\", \"en\") -> " + settings.replace("lang", "en"));
        System.out.println("replace(\"missingKey\", \"123\") -> " + settings.replace("missingKey", "123"));
        System.out.println("Стан мапи: " + settings);
        System.out.println("Чи додався missingKey? " + settings.containsKey("missingKey"));
    }

    // Завдання 4: Міні-перекладач
    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    public static void task4() {
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("sun", "сонце");
        dict.put("cat", "кіт");

        String[] tests = {"Apple", "  BOOK  ", "unknown", null};
        for (String t : tests) {
            System.out.println("\"" + t + "\" -> " + translate(dict, t));
        }
    }

    // Завдання 5: Авторизація
    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    public static void task5() {
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("alex", "qwerty");
        credentials.put("maria", "pass123");
        credentials.put("oleg", "admin");
        credentials.put("iryna", "12345");

        System.out.println("alex / qwerty -> " + login(credentials, "alex", "qwerty"));
        System.out.println("alex / wrong -> " + login(credentials, "alex", "wrong"));
        System.out.println("petro / 111 -> " + login(credentials, "petro", "111"));
    }

    // Завдання 6: Бонусні бали
    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int current = map.getOrDefault(client, 0);
        if (cost > 0 && current >= cost) {
            map.put(client, current - cost);
            return true;
        }
        return false;
    }

    public static void task6() {
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Андрій", 50);
        System.out.println("Після першого нарахування: " + bonuses);
        addPoints(bonuses, "Андрій", 30);
        System.out.println("Після повторного нарахування: " + bonuses);
        System.out.println("Списати 40 балів: " + spendPoints(bonuses, "Андрій", 40) + " -> " + bonuses);
        System.out.println("Списати 100 балів: " + spendPoints(bonuses, "Андрій", 100) + " -> " + bonuses);
    }

    // ===================== Блок 2 =====================

    // Завдання 7: Три способи обходу
    public static void task7() {
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Математика", 88);
        grades.put("SQL", 92);
        grades.put("Фізика", 70);
        grades.put("Git", 100);

        System.out.println("--- keySet() ---");
        for (String subject : grades.keySet()) {
            System.out.println("Предмет: " + subject);
        }

        System.out.println("--- values() ---");
        int sum = 0;
        for (Integer g : grades.values()) {
            sum += g;
        }
        System.out.println("Сума: " + sum + ", середній бал: " + f((double) sum / grades.size()));

        System.out.println("--- entrySet() ---");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Завдання 8: Найдорожча / найдешевша страва
    public static void task8() {
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 120.0);
        menu.put("Вареники", 95.0);
        menu.put("Стейк", 350.0);
        menu.put("Салат", 80.0);
        menu.put("Піца", 210.0);
        menu.put("Морозиво", 60.0);

        String maxName = null, minName = null;
        double maxPrice = Double.MIN_VALUE, minPrice = Double.MAX_VALUE, sum = 0;
        for (Map.Entry<String, Double> e : menu.entrySet()) {
            double price = e.getValue();
            sum += price;
            if (price > maxPrice) {
                maxPrice = price;
                maxName = e.getKey();
            }
            if (price < minPrice) {
                minPrice = price;
                minName = e.getKey();
            }
        }
        System.out.println("Найдорожча: " + maxName + " - " + f(maxPrice) + " грн");
        System.out.println("Найдешевша: " + minName + " - " + f(minPrice) + " грн");
        System.out.println("Середня ціна: " + f(sum / menu.size()) + " грн");
    }

    // Завдання 9: Масове оновлення цін
    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            double oldPrice = entry.getValue();
            entry.setValue(oldPrice * (1 + percent / 100.0));
        }
    }

    public static void printPrices(HashMap<String, Double> prices) {
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + f(e.getValue()) + " грн");
        }
    }

    public static void task9() {
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Хліб", 30.0);
        prices.put("Молоко", 45.0);
        prices.put("Сир", 220.0);
        prices.put("Яйця", 70.0);
        prices.put("Масло", 130.0);

        System.out.println("Початкові ціни:");
        printPrices(prices);
        applyPercentChange(prices, 10);
        System.out.println("Після +10%:");
        printPrices(prices);
        applyPercentChange(prices, -5);
        System.out.println("Після -5%:");
        printPrices(prices);
    }

    // Завдання 10: ConcurrentModificationException та Iterator
    public static void task10() {
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ноутбук", 5);
        stock.put("Мишка", 0);
        stock.put("Клавіатура", 3);
        stock.put("Монітор", 0);
        stock.put("Кабель", 12);
        stock.put("Навушники", 7);

        HashMap<String, Integer> bad = new HashMap<>(stock);
        try {
            for (String k : bad.keySet()) {
                if (bad.get(k) <= 0) {
                    bad.remove(k);
                }
            }
            System.out.println("Цього разу виняток не виник (видалення випало на останній елемент), але так робити не можна!");
        } catch (ConcurrentModificationException e) {
            System.out.println("💥 Спіймано ConcurrentModificationException: remove() у for-each заборонений!");
        }

        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("✅ Після очищення через Iterator: " + stock);
    }

    // Завдання 11: Фільтрація студентів
    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> e : all.entrySet()) {
            if (e.getValue() >= minScore) {
                passed.put(e.getKey(), e.getValue());
            }
        }
        return passed;
    }

    public static void task11() {
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваленко", 85);
        results.put("Шевченко", 55);
        results.put("Бондаренко", 72);
        results.put("Мельник", 48);
        results.put("Ткаченко", 91);
        results.put("Кравчук", 60);
        results.put("Олійник", 39);

        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Розмір вихідної мапи: " + results.size());
        System.out.println("Склали іспит (" + passed.size() + "): " + passed);
    }

    // Завдання 12: Пошук ключів за значенням
    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (e.getValue().equals(targetCountry)) {
                cities.add(e.getKey());
            }
        }
        return cities;
    }

    public static void task12() {
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        System.out.println("Україна: " + findCitiesByCountry(countryByCity, "Україна"));
        System.out.println("Польща: " + findCitiesByCountry(countryByCity, "Польща"));
    }

    // ===================== Блок 3 =====================

    // Завдання 13: Частота слів
    public static void task13() {
        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        System.out.println("Таблиця частот:");
        int max = 0;
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
            if (e.getValue() > max) {
                max = e.getValue();
            }
        }
        System.out.print("Найчастіше (" + max + " разів): ");
        ArrayList<String> top = new ArrayList<>();
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            if (e.getValue() == max) {
                top.add(e.getKey());
            }
        }
        System.out.println(top);
    }

    // Завдання 14: Частота літер та анаграми
    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (c == ' ') {
                continue;
            }
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    public static void task14() {
        String[][] pairs = {{"listen", "silent"}, {"Java", "avaj"}, {"hello", "world"}};
        for (String[] p : pairs) {
            System.out.println("(" + p[0] + ", " + p[1] + ") -> " + areAnagrams(p[0], p[1]));
        }
        System.out.println("Літери слова \"banana\": " + countChars("banana"));
    }

    // Завдання 15: Голосування
    public static void task15() {
        ArrayList<String> ballots = new ArrayList<>();
        String[] votes = {"Олена", "Андрій", "Олена", "Марія", "Андрій", "Олена",
                "Марія", "Олена", "Андрій", "Марія", "Олена", "Андрій"};
        for (String v : votes) {
            ballots.add(v);
        }

        HashMap<String, Integer> tally = new HashMap<>();
        for (String b : ballots) {
            tally.put(b, tally.getOrDefault(b, 0) + 1);
        }

        String winner = null;
        int best = -1;
        for (Map.Entry<String, Integer> e : tally.entrySet()) {
            double percent = e.getValue() * 100.0 / ballots.size();
            System.out.println(e.getKey() + ": " + e.getValue() + " голосів (" + f(percent) + "%)");
            if (e.getValue() > best) {
                best = e.getValue();
                winner = e.getKey();
            }
        }
        System.out.println("🏆 Переможець: " + winner);
    }

    // Завдання 16: Продажі за категоріями
    public static void task16() {
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};

        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            totalByCategory.put(categories[i], totalByCategory.getOrDefault(categories[i], 0.0) + amounts[i]);
        }

        String topCat = null;
        double topSum = -1;
        for (Map.Entry<String, Double> e : totalByCategory.entrySet()) {
            System.out.println(e.getKey() + ": " + f(e.getValue()) + " грн");
            if (e.getValue() > topSum) {
                topSum = e.getValue();
                topCat = e.getKey();
            }
        }
        System.out.println("Найбільші витрати: " + topCat + " (" + f(topSum) + " грн)");
    }

    // Завдання 17: Об'єднання складів
    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> result = new HashMap<>(a);
        for (Map.Entry<String, Integer> e : b.entrySet()) {
            result.put(e.getKey(), result.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        return result;
    }

    public static void task17() {
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Ноутбук", 5);
        warehouseA.put("Мишка", 20);
        warehouseA.put("Монітор", 8);

        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Мишка", 15);
        warehouseB.put("Монітор", 2);
        warehouseB.put("Клавіатура", 10);

        HashMap<String, Integer> merged = mergeStocks(warehouseA, warehouseB);
        System.out.println("Склад A: " + warehouseA);
        System.out.println("Склад B: " + warehouseB);
        System.out.println("Об'єднаний: " + merged);
    }

    // Завдання 18: Кошик vs склад
    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        boolean ok = true;
        for (Map.Entry<String, Integer> e : order.entrySet()) {
            int have = warehouse.getOrDefault(e.getKey(), 0);
            if (have < e.getValue()) {
                System.out.println("  ❌ Не вистачає: " + e.getKey() + " (є " + have + ", потрібно " + e.getValue() + ")");
                ok = false;
            }
        }
        if (ok) {
            for (Map.Entry<String, Integer> e : order.entrySet()) {
                warehouse.put(e.getKey(), warehouse.get(e.getKey()) - e.getValue());
            }
        }
        return ok;
    }

    public static void task18() {
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 5);
        warehouse.put("Мишка", 10);
        warehouse.put("Монітор", 3);

        HashMap<String, Integer> order1 = new HashMap<>();
        order1.put("Ноутбук", 2);
        order1.put("Мишка", 4);

        HashMap<String, Integer> order2 = new HashMap<>();
        order2.put("Монітор", 5);
        order2.put("Клавіатура", 1);

        System.out.println("Замовлення 1: " + order1);
        if (canFulfillOrder(warehouse, order1)) {
            System.out.println("  ✅ Виконано. Залишки: " + warehouse);
        }
        System.out.println("Замовлення 2: " + order2);
        if (!canFulfillOrder(warehouse, order2)) {
            System.out.println("  Замовлення не виконано. Залишки без змін: " + warehouse);
        }
    }

    // ===================== Блок 4 =====================

    // Завдання 19: Довідник студентів
    static class Student {
        private String id;
        private String fullName;
        private double gpa;

        public Student(String id, String fullName, double gpa) {
            this.id = id;
            this.fullName = fullName;
            this.gpa = gpa;
        }

        public String getId() {
            return id;
        }

        public String getFullName() {
            return fullName;
        }

        public double getGpa() {
            return gpa;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return id + " " + fullName + " (gpa=" + gpa + ")";
        }
    }

    public static void task19() {
        HashMap<String, Student> registry = new HashMap<>();
        Student[] list = {
                new Student("ST-101", "Іваненко Петро", 85.0),
                new Student("ST-102", "Коваль Марія", 55.0),
                new Student("ST-103", "Сидоренко Олег", 72.5),
                new Student("ST-104", "Гриценко Анна", 48.0)
        };
        for (Student s : list) {
            registry.put(s.getId(), s);
        }

        Student found = registry.get("ST-102");
        System.out.println("Знайдено: " + found);
        found.setGpa(65.0);
        System.out.println("Після оновлення gpa: " + registry.get("ST-102"));

        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getGpa() < 60.0) {
                it.remove();
            }
        }
        System.out.println("Після видалення gpa < 60: " + registry.values());
    }

    // Завдання 20: Власний клас як ключ
    static class Point2D {
        // x і y final: ключ незмінний, тому hashCode() не зміниться,
        // поки об'єкт лежить у HashMap, і get() завжди знайде запис.
        private final int x;
        private final int y;

        public Point2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Point2D p = (Point2D) o;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + ";" + y + ")";
        }
    }

    public static void task20() {
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 1), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 5), "Ліс");

        System.out.println("Клітинка (2;3): " + mapCells.get(new Point2D(2, 3)));
        System.out.println("Клітинка (9;9): " + mapCells.get(new Point2D(9, 9)));
        System.out.println("Усі клітинки: " + mapCells);
    }

    // Завдання 21: ConfigManager
    static class ConfigManager {
        private HashMap<String, String> params = new HashMap<>();

        public void setParam(String key, String value) {
            if (key == null || key.trim().isEmpty()) {
                return;
            }
            params.put(key, value);
        }

        public String getParam(String key, String defaultValue) {
            return params.getOrDefault(key, defaultValue);
        }

        public HashMap<String, String> getAllParamsCopy() {
            return new HashMap<>(params);
        }
    }

    public static void task21() {
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("lang", "uk");
        cfg.setParam("", "ignored");
        cfg.setParam(null, "ignored");

        System.out.println("theme = " + cfg.getParam("theme", "light"));
        System.out.println("fontSize = " + cfg.getParam("fontSize", "14") + " (за замовчуванням)");

        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Розмір copy після clear(): " + copy.size());
        System.out.println("Налаштування всередині cfg: " + cfg.getAllParamsCopy() + " ✅");
    }

    // Завдання 22: StoreCatalog + Product
    static class Product {
        private String sku;
        private String name;
        private double price;

        public Product(String sku, String name, double price) {
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        public String getSku() {
            return sku;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return sku + " " + name + " (" + f(price) + " грн)";
        }
    }

    static class StoreCatalog {
        private HashMap<String, Product> productsBySku = new HashMap<>();

        public boolean addProduct(Product p) {
            if (p == null || productsBySku.containsKey(p.getSku())) {
                return false;
            }
            productsBySku.put(p.getSku(), p);
            return true;
        }

        public Product findBySku(String sku) {
            return productsBySku.get(sku);
        }

        public int removeExpensive(double maxPrice) {
            int removed = 0;
            Iterator<Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().getPrice() > maxPrice) {
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        public double getAveragePrice() {
            if (productsBySku.isEmpty()) {
                return 0.0;
            }
            double sum = 0;
            for (Product p : productsBySku.values()) {
                sum += p.getPrice();
            }
            return sum / productsBySku.size();
        }

        public int size() {
            return productsBySku.size();
        }
    }

    public static void task22() {
        StoreCatalog catalog = new StoreCatalog();
        System.out.println("Додано SKU-1: " + catalog.addProduct(new Product("SKU-1", "Ноутбук", 28000.0)));
        System.out.println("Додано SKU-2: " + catalog.addProduct(new Product("SKU-2", "Мишка", 1200.0)));
        System.out.println("Додано SKU-3: " + catalog.addProduct(new Product("SKU-3", "Кабель", 250.0)));
        System.out.println("Дублікат SKU-2: " + catalog.addProduct(new Product("SKU-2", "Інша мишка", 999.0)));

        System.out.println("Пошук SKU-3: " + catalog.findBySku("SKU-3"));
        System.out.println("Середня ціна: " + f(catalog.getAveragePrice()) + " грн");
        int removed = catalog.removeExpensive(5000.0);
        System.out.println("Видалено дорожчих за 5000: " + removed + ", залишилось: " + catalog.size());
        System.out.println("Нова середня ціна: " + f(catalog.getAveragePrice()) + " грн");
    }

    // Завдання 23: Реєстр фігур
    static abstract class Shape {
        private String id;

        public Shape(String id) {
            this.id = id;
        }

        public String getId() {
            return id;
        }

        public abstract double getArea();
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(String id, double radius) {
            super(id);
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        public Rectangle(String id, double width, double height) {
            super(id);
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    public static void task23() {
        HashMap<String, Shape> canvas = new HashMap<>();
        Shape[] shapes = {
                new Circle("C-1", 3.0),
                new Circle("C-2", 1.5),
                new Rectangle("R-1", 5.0, 4.0),
                new Rectangle("R-2", 2.0, 3.0)
        };
        for (Shape s : shapes) {
            canvas.put(s.getId(), s);
        }

        Shape c1 = canvas.get("C-1");
        System.out.println("C-1: площа = " + f(c1.getArea()));

        double total = 0;
        for (Shape s : canvas.values()) {
            total += s.getArea();
        }
        System.out.println("Сумарна площа: " + f(total));

        Iterator<Map.Entry<String, Shape>> it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> e = it.next();
            if (e.getValue().getArea() < 15.0) {
                System.out.println("🗑️ Видалено " + e.getKey() + " (площа " + f(e.getValue().getArea()) + ")");
                it.remove();
            }
        }
        System.out.println("Залишилось фігур: " + canvas.size());
    }

    // Завдання 24: Обробники команд
    interface Command {
        void execute();
    }

    static class HelpCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Доступні команди: /help, /status, /version");
        }
    }

    static class StatusCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Статус: усі системи працюють нормально");
        }
    }

    static class VersionCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Версія програми: 1.0.0");
        }
    }

    public static void task24() {
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            System.out.print(name + " -> ");
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Невідома команда");
            }
        }
    }

    // ===================== Блок 5 =====================

    // Завдання 25: Групування студентів
    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    public static void task25() {
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Іваненко");
        addStudentToGroup(groups, "КН-11", "Петренко");
        addStudentToGroup(groups, "КН-12", "Сидоренко");
        addStudentToGroup(groups, "КН-12", "Коваль");
        addStudentToGroup(groups, "ІПЗ-11", "Мельник");
        addStudentToGroup(groups, "ІПЗ-11", "Шевчук");

        for (Map.Entry<String, ArrayList<String>> e : groups.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + " (студентів: " + e.getValue().size() + ")");
        }
    }

    // Завдання 26: Унікальні відвідувачі подій
    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        map.get(event).add(visitor);
    }

    public static void task26() {
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Максим");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Анна");

        for (Map.Entry<String, HashSet<String>> e : eventVisitors.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + " (унікальних: " + e.getValue().size() + ")");
        }

        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Спільні відвідувачі: " + common);
    }

    // Завдання 27: Вектори
    static class Vector2D {
        private double x;
        private double y;

        public Vector2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double length() {
            return Math.sqrt(x * x + y * y);
        }

        @Override
        public String toString() {
            return "(" + x + "; " + y + ")";
        }
    }

    public static void task27() {
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(6, 8));
        vectors.put("v4", new Vector2D(0, 5));
        vectors.put("v5", new Vector2D(-2, 7));

        HashMap<String, Double> lengths = new HashMap<>();
        String maxName = null;
        double maxLen = -1;
        for (Map.Entry<String, Vector2D> e : vectors.entrySet()) {
            double len = e.getValue().length();
            lengths.put(e.getKey(), len);
            if (len > maxLen) {
                maxLen = len;
                maxName = e.getKey();
            }
        }
        for (Map.Entry<String, Double> e : lengths.entrySet()) {
            System.out.println(e.getKey() + " " + vectors.get(e.getKey()) + " -> довжина " + f(e.getValue()));
        }
        System.out.println("Найдовший: " + maxName + " (" + f(maxLen) + ")");
    }

    // Завдання 28: Банківські транзакції
    static class Transaction {
        private String client;
        private double amount;

        public Transaction(String client, double amount) {
            this.client = client;
            this.amount = amount;
        }

        public String getClient() {
            return client;
        }

        public double getAmount() {
            return amount;
        }
    }

    public static void task28() {
        ArrayList<Transaction> list = new ArrayList<>();
        list.add(new Transaction("Олег", 5000.0));
        list.add(new Transaction("Анна", 3000.0));
        list.add(new Transaction("Олег", -1200.0));
        list.add(new Transaction("Ірина", 7000.0));
        list.add(new Transaction("Анна", -500.0));
        list.add(new Transaction("Ірина", -2500.0));
        list.add(new Transaction("Олег", 800.0));
        list.add(new Transaction("Анна", 1500.0));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (Transaction t : list) {
            finalBalances.put(t.getClient(), finalBalances.getOrDefault(t.getClient(), 0.0) + t.getAmount());
            txCounts.put(t.getClient(), txCounts.getOrDefault(t.getClient(), 0) + 1);
        }

        String best = null;
        double bestBalance = Double.NEGATIVE_INFINITY;
        for (Map.Entry<String, Double> e : finalBalances.entrySet()) {
            System.out.println(e.getKey() + ": баланс " + f(e.getValue()) + " грн, операцій: " + txCounts.get(e.getKey()));
            if (e.getValue() > bestBalance) {
                bestBalance = e.getValue();
                best = e.getKey();
            }
        }
        System.out.println("💰 Найбільший баланс: " + best + " (" + f(bestBalance) + " грн)");
    }

    // Завдання 29: Інвентар та крафт
    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> e : recipe.entrySet()) {
            if (inv.getOrDefault(e.getKey(), 0) < e.getValue()) {
                return false;
            }
        }
        for (Map.Entry<String, Integer> e : recipe.entrySet()) {
            inv.put(e.getKey(), inv.get(e.getKey()) - e.getValue());
        }
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == 0) {
                it.remove();
            }
        }
        return true;
    }

    public static void task29() {
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);

        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println("Інвентар: " + inventory);
        System.out.println("Крафт меча №1: " + craftItem(inventory, swordRecipe) + " -> " + inventory);
        System.out.println("Крафт меча №2: " + craftItem(inventory, swordRecipe) + " -> " + inventory);
    }

    // Завдання 30: Фінальний підсумок
    public static void runFinalSummary() {
        // 1. Індексація об'єктів за ключем
        HashMap<String, Product> products = new HashMap<>();
        products.put("SKU-1", new Product("SKU-1", "Ноутбук", 28000.0));
        products.put("SKU-2", new Product("SKU-2", "Мишка", 1200.0));
        products.put("SKU-3", new Product("SKU-3", "Кабель", 250.0));

        // 2. Частотний лічильник через getOrDefault
        String[] sales = {"SKU-1", "SKU-2", "SKU-2", "SKU-3", "SKU-2", "SKU-3"};
        HashMap<String, Integer> counter = new HashMap<>();
        for (String s : sales) {
            counter.put(s, counter.getOrDefault(s, 0) + 1);
        }
        System.out.println("Лічильник продажів: " + counter);

        // 3. Обхід через entrySet()
        for (Map.Entry<String, Product> e : products.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue() + ", продано: " + counter.getOrDefault(e.getKey(), 0));
        }

        // 4. Безпечне видалення через Iterator
        Iterator<Map.Entry<String, Product>> it = products.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getPrice() < 300.0) {
                it.remove();
            }
        }
        System.out.println("Після видалення дешевих товарів: " + products.keySet());

        // 5. Інкапсуляція із захисною копією
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("mode", "test");
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Захисна копія працює: cfg досі містить " + cfg.getAllParamsCopy().size() + " параметр");

        // 6. Поліморфізм у HashMap
        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("C-1", new Circle("C-1", 2.0));
        shapes.put("R-1", new Rectangle("R-1", 3.0, 4.0));
        double total = 0;
        for (Shape s : shapes.values()) {
            total += s.getArea();
        }
        System.out.println("Сумарна площа фігур (поліморфно): " + f(total));
    }

    public static void task30() {
        runFinalSummary();
        System.out.println();
        System.out.println("Не забудьте: mvn clean test-compile, потім git add / commit / push.");
    }

    // ===================== Меню =====================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nВведіть номер завдання (1-30, 0 — вихід): ");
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
                default: System.out.println("Завдання з таким номером немає (1-30).");
            }
        }
    }
}