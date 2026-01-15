package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.util.Collections;

public class MemoryManager {

    private static final Preferences prefs = Gdx.app.getPreferences("GravityFlipRunner_Saves");

    public static boolean loadIsSoundOn() {
        return prefs.getBoolean("isSoundOn", true);
    }

    public static void saveSoundSettings(boolean isOn) {
        prefs.putBoolean("isSoundOn", isOn);
        prefs.flush();
    }

    public static boolean loadIsMusicOn() {
        return prefs.getBoolean("isMusicOn", true);
    }

    public static void saveMusicSettings(boolean isOn) {
        prefs.putBoolean("isMusicOn", isOn);
        prefs.flush();
    }

    public static ArrayList<Integer> loadRecordsTable() {
        if (prefs.contains("recordTable")) {
            String data = prefs.getString("recordTable");
            ArrayList<Integer> list = new Json().fromJson(ArrayList.class, data);
            return list != null ? list : new ArrayList<Integer>();
        }
        return new ArrayList<Integer>();
    }

    public static void saveTableOfRecords(ArrayList<Integer> table) {
        prefs.putString("recordTable", new Json().toJson(table));
        prefs.flush();
    }

    public static boolean isNewRecord(int score) {
        ArrayList<Integer> data = loadRecordsTable();
        if (data.size() < 5) return true;
        return score > data.get(data.size() - 1);
    }

    public static void addNewScore(int val) {
        ArrayList<Integer> list = loadRecordsTable();
        list.add(val);
        Collections.sort(list, Collections.reverseOrder());

        if (list.size() > 5) {
            ArrayList<Integer> top = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                top.add(list.get(i));
            }
            saveTableOfRecords(top);
        } else {
            saveTableOfRecords(list);
        }
    }

    public static ArrayList<Integer> getTop5Records() {
        ArrayList<Integer> res = loadRecordsTable();
        while (res.size() < 5) res.add(0);

        if (res.size() > 5) {
            return new ArrayList<>(res.subList(0, 5));
        }
        return res;
    }

    public static void clearAllData() {
        prefs.clear();
        prefs.flush();
    }
}
