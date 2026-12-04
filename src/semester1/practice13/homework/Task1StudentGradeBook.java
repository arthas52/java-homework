package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.trim().isEmpty() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        return sum / grades.size();
    }

    public String getBestSubject() {
        if (grades.isEmpty()) {
            return "Немає";
        }
        String best = null;
        int bestScore = -1;
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > bestScore) {
                bestScore = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < minPassScore) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        System.out.println("================ 🎓 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        System.out.println("Студент: " + book.getStudentName());

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println();
        System.out.println("--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.println(String.format(Locale.US, "  • Середній бал:      %.2f", book.getAverageGrade()));
        String best = book.getBestSubject();
        System.out.println("  • Найкращий предмет: " + best + " (" + book.getGrade(best) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        // назви предметів, що будуть видалені (для виведення)
        ArrayList<String> failing = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : book.getGradesCopy().entrySet()) {
            if (entry.getValue() < 60) {
                failing.add(entry.getKey());
            }
        }
        Collections.sort(failing);

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");
        int removed = book.removeFailingSubjects(60);
        System.out.println("  🗑️ Видалено предметів: " + removed + " (" + String.join(", ", failing) + ")");
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.println(String.format(Locale.US, "  • Новий середній бал:   %.2f", book.getAverageGrade()));

        System.out.println();
        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size()
                + " | Розмір у журналі: " + book.getGradesCopy().size() + " ✅");
        System.out.println("================================================================");
    }
}