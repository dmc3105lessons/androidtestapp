package ru.dmc3105.testapplicationandroid.data;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.lifecycle.LiveData;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LocalGreetingRepository implements GreetingRepository{
    private static final String PREFS_NAME = "app_prefs";
    public static final String KEY_TAPS = "taps";
    public static final String KEY_LAST_NAME = "last_name";

    private final SharedPreferences prefs;
    private final GreetingDao dao;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    public LocalGreetingRepository(Context context) {
        Context appContext = context.getApplicationContext();
        prefs = appContext.getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        dao = AppDatabase.get(appContext).greetingDao();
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
    public LiveData<List<GreetingRecord>> getHistory() {
        return dao.observeAll();
    }

    @Override
    public void addGreeting(String name) {
        var greeting = new GreetingRecord(0, name, LocalTime.now());
        io.execute(() -> dao.insert(greeting));
    }

    @Override
    public void clearHistory() {
        io.execute(dao::deleteAll);
    }

    @Override
    public void clear() {
        prefs.edit().clear().apply();
        clearHistory();
    }
}
