package com.kodilla.tictactoe.ranking;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class RankingManager {

    private static final String FILE_NAME = "ranking.dat";
    private Map<String, Integer> ranking = new HashMap<>();

    public RankingManager() {
        load();
    }

    public void addWin(String player) {
        ranking.put(player, ranking.getOrDefault(player, 0) + 1);
        save();
    }

    public Map<String, Integer> getRanking() {
        return ranking;
    }

    public void reset() {
        ranking.clear();
        save();
    }

    private void save() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(ranking);
        } catch (IOException e) {
            System.out.println("Nie udało się zapisać rankingu");
        }
    }

    @SuppressWarnings("unchecked")
    private void load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            ranking = (Map<String, Integer>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Nie udało się wczytać rankingu");
        }
    }

    public void printRanking() {
        System.out.println("=== RANKING ===");
        ranking.forEach((k, v) -> System.out.println(k + " : " + v));
    }

    public void resetRanking() {
        ranking.clear();
        save();
    }
}