package semester1.practice14.homework;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    /** Повертає старий рахунок гравця або -1, якщо гравець новий (або дані некоректні). */
    public int registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.trim().isEmpty()) {
            return -1;
        }
        int oldScore = -1;
        if (playerScores.containsKey(nickname)) {
            oldScore = playerScores.get(nickname);
            rankedPlayers.remove(oldScore); // прибираємо "привида" зі старим рейтингом
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
        return oldScore;
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public void printTopPlayers(int limit) {
        int place = 1;
        for (Map.Entry<Integer, String> e : rankedPlayers.entrySet()) {
            if (place > limit) {
                break;
            }
            System.out.println("    #" + place + " | " + String.format("%-10s", e.getValue()) + " — " + e.getKey() + " балів");
            place++;
        }
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new LinkedHashMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }

    public NavigableMap<Integer, String> getRankedPlayers() {
        return rankedPlayers;
    }

    public int size() {
        return playerScores.size();
    }
}

public class Task2LeaderboardSortedRegistry {
    public static void main(String[] args) {
        System.out.println("================ РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ================");
        LeaderboardRegistry reg = new LeaderboardRegistry();

        System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");
        reg.registerOrUpdatePlayer("CyberWolf", 1450);
        reg.registerOrUpdatePlayer("NovaStar", 2100);
        reg.registerOrUpdatePlayer("ByteNinja", 1820);
        reg.registerOrUpdatePlayer("PixelQueen", 2480);
        reg.registerOrUpdatePlayer("ShadowFox", 1290);
        reg.registerOrUpdatePlayer("IronByte", 1960);
        System.out.println("  Додано 6 гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");

        int old = reg.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("  ⬆️ Оновлено рахунок гравця 'ByteNinja': " + old + " -> 2220 (старий ключ "
                + old + " видалено з TreeMap)");

        System.out.println();
        System.out.println("[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
        System.out.println("  Бали гравця 'NovaStar':    " + reg.getScore("NovaStar"));
        int ghost = reg.getScore("GhostPlayer");
        System.out.println("  Бали гравця 'GhostPlayer': " + ghost + (ghost == -1 ? " (гравця не знайдено)" : ""));

        System.out.println();
        System.out.println("[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
        System.out.println("  Повний рейтинг за спаданням (" + reg.size() + " гравців):");
        reg.printTopPlayers(reg.size());
        Map.Entry<Integer, String> first = reg.getRankedPlayers().firstEntry();
        Map.Entry<Integer, String> last = reg.getRankedPlayers().lastEntry();
        System.out.println("  🏆 Лідер турніру (firstEntry):    " + first.getValue() + " (" + first.getKey() + ")");
        System.out.println("  📉 Останнє місце (lastEntry):     " + last.getValue() + " (" + last.getKey() + ")");

        StringBuilder top3 = new StringBuilder("[");
        int i = 0;
        for (Map.Entry<Integer, String> e : reg.getRankedPlayers().entrySet()) {
            if (i == 3) {
                break;
            }
            if (i > 0) {
                top3.append(", ");
            }
            top3.append(e.getValue()).append("=").append(e.getKey());
            i++;
        }
        top3.append("]");
        System.out.println("  🎯 ТОП-3 гравців:                 " + top3);

        Map<Integer, String> range = reg.getPlayersInScoreRange(2300, 1800);
        System.out.println("  📊 Діапазон балів [2300 .. 1800] (subMap): " + range + " (" + range.size() + " гравці)");

        System.out.println();
        System.out.println("[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
        try {
            TreeMap<Integer, String> treeMap = new TreeMap<>(Collections.reverseOrder());
            treeMap.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
        }
        System.out.println("  🛡️ Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
        Map<String, Integer> snapshot = reg.getScoresSnapshot();
        snapshot.put("HACKER", 99999);
        System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + reg.getScore("HACKER")
                + " | Реальний розмір реєстру: " + reg.size() + " (Захисна копія працює!)");
        System.out.println("================================================================================");
    }
}