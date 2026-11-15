package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1WrapperAndAutoboxingMemory {

    public static void main(String[] args) {
        System.out.println("================ ДОСЛІДЖЕННЯ WRAPPER CLASSES ТА INTEGER CACHE ================");

        System.out.println("[1. ЕКСПЕРИМЕНТ: INTEGER CACHE [-128..127] (== проти .equals())]:");
        inspectIntegerCache(new int[]{-128, -50, 0, 127, 128, 500, 2026});

        System.out.println();
        System.out.println("[2. AUTOBOXING / UNBOXING ПІД КАПОТОМ ТА ЗАХИСТ ВІД NULL]:");
        demonstrateAutoboxingUnderTheHood();

        System.out.println();
        System.out.println("[3. ПАРСИНГ РЯДКІВ (Integer.parseInt) ТА ЕКСТРЕМУМИ (MAX_VALUE / MIN_VALUE)]:");
        String[] rawPackets = {"  145 ", "-30", "ERR_404", "980", "", null, "2147483647", "-85"};
        List<Integer> validData = parseTelemetryStream(rawPackets);
        printExtremesAndStats(validData);
        System.out.println("==============================================================================");
    }

    public static void inspectIntegerCache(int[] testValues) {
        for (int val : testValues) {
            Integer first = Integer.valueOf(val);
            Integer second = Integer.valueOf(val);
            boolean sameReference = (first == second);
            boolean sameValue = first.equals(second);
            String source = (val >= -128 && val <= 127) ? "IntegerCache" : "Новий об'єкт у Heap!";
            System.out.println(String.format("  Значення: %5d | (a == b): %-5s | a.equals(b): %-5s | Джерело: %s",
                    val, sameReference, sameValue, source));
        }
    }

    public static void demonstrateAutoboxingUnderTheHood() {
        // Явне та неявне пакування / розпакування
        Integer boxedInt = Integer.valueOf(42);
        int unboxedInt = boxedInt.intValue();
        Double boxedDouble = Double.valueOf(3.14);
        double unboxedDouble = boxedDouble.doubleValue();
        Boolean boxedBoolean = Boolean.valueOf(true);
        boolean unboxedBoolean = boxedBoolean.booleanValue();
        System.out.println("  Явне пакування: Integer.valueOf(42) -> " + boxedInt + " | Розпакування: .intValue() -> " + unboxedInt);
        System.out.println("  Явне пакування: Double.valueOf(3.14) -> " + boxedDouble + " | Розпакування: .doubleValue() -> " + unboxedDouble);
        System.out.println("  Явне пакування: Boolean.valueOf(true) -> " + boxedBoolean + " | Розпакування: .booleanValue() -> " + unboxedBoolean);
        Integer autoBoxed = 42; // компілятор сам підставить Integer.valueOf(42)
        int autoUnboxed = autoBoxed; // компілятор сам підставить autoBoxed.intValue()
        System.out.println("  Неявне (автопакування): Integer autoBoxed = 42 -> " + autoBoxed + ", int autoUnboxed -> " + autoUnboxed);

        // Захист від NullPointerException при розпакуванні
        List<Integer> sensorData = Arrays.asList(45, null, -12, 88, null, 102);
        System.out.println("  Вхідний список із датчиків (з null): " + sensorData);
        int sum = 0;
        List<Integer> skippedIndexes = new ArrayList<>();
        for (int i = 0; i < sensorData.size(); i++) {
            Integer value = sensorData.get(i);
            if (value == null) {
                skippedIndexes.add(i);
                continue;
            }
            sum += value.intValue();
        }
        System.out.println("  ⚠️ Пропущено null-елементи на індексах " + skippedIndexes
                + " (запобігання NullPointerException при intValue()!)");
        System.out.println("  Сума валідних розпакованих елементів: " + sum);
    }

    public static List<Integer> parseTelemetryStream(String[] rawPackets) {
        List<Integer> result = new ArrayList<>();
        for (String packet : rawPackets) {
            if (packet == null || packet.trim().isEmpty()) {
                System.out.println("  ❌ Порожній або null-пакет відхилено");
                continue;
            }
            String cleaned = packet.trim();
            try {
                result.add(Integer.parseInt(cleaned));
            } catch (NumberFormatException e) {
                System.out.println("  ❌ Пакет '" + cleaned + "' відхилено (NumberFormatException)");
            }
        }
        return result;
    }

    public static void printExtremesAndStats(List<Integer> validData) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        long sum = 0;
        System.out.println("  Початкові межі пошуку: min = " + min + " (MAX_VALUE), max = " + max + " (MIN_VALUE)");
        System.out.println("  Успішно розпізнаний список Integer: " + validData);
        for (Integer value : validData) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
            sum += value;
        }
        System.out.println("  Знайдений мінімум: " + min + " | Знайдений максимум: " + max + " | Сума: " + sum);

        // Капкан видалення: за індексом проти за об'єктом
        List<Integer> copy = new ArrayList<>(validData);
        Integer removedByIndex = copy.remove(0);
        System.out.println("  remove(0) (за індексом) видалив елемент: " + removedByIndex + " -> " + copy);

        List<Integer> main = new ArrayList<>(validData);
        main.remove(Integer.valueOf(-30));
        System.out.println("  Після remove(Integer.valueOf(-30)) (за значенням): " + main);
    }
}