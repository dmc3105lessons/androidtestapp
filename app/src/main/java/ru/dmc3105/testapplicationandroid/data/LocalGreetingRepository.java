package ru.dmc3105.testapplicationandroid.data;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.lifecycle.MutableLiveData;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LocalGreetingRepository implements GreetingRepository{
    private static final String PREFS_NAME = "app_prefs";
    public static final String KEY_TAPS = "taps";
    public static final String KEY_LAST_NAME = "last_name";
    public static final String KEY_LAST_ID = "last_id";

    private final SharedPreferences prefs;
    private MutableLiveData<List<GreetingRecord>> history = new MutableLiveData<>(new ArrayList<>());
    private int lastId;

    public LocalGreetingRepository(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        lastId = prefs.getInt(KEY_LAST_ID, 0);
    }

    @Override
    public int getTaps() {
        return prefs.getInt(KEY_TAPS, 0);
    }

    @Override
    public void saveTaps(int taps) {
        prefs.edit().putInt(KEY_TAPS, taps).apply();
    }

    @Override
    public String getLastName() {
        return prefs.getString(KEY_LAST_NAME, "");
    }

    @Override
    public void saveLastName(String lastName) {
        prefs.edit().putString(KEY_LAST_NAME, lastName).apply();
    }

    @Override
    public MutableLiveData<List<GreetingRecord>> getHistory() {
        return history;
    }

    @Override
    public void addGreeting(String name) {
        var greeting = new GreetingRecord(lastId++, name, LocalTime.now());
        List<GreetingRecord> next = new ArrayList<>();
        next.add(greeting);
        var current = history.getValue();
        if (current != null)
        {
            next.addAll(current);
        }
        history.setValue(next);

        prefs.edit().putInt(KEY_LAST_ID, lastId).apply();
    }

    @Override
    public void clearHistory() {
        history.setValue(Collections.emptyList());
    }

    @Override
    public void clear() {
        prefs.edit().clear().apply();
        clearHistory();
    }
}
