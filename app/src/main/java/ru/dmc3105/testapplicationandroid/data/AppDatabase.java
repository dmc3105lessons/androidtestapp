package ru.dmc3105.testapplicationandroid.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {GreetingRecord.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;

    public abstract GreetingDao greetingDao();

    public static AppDatabase get(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class){
                if (instance == null) {
                    instance = new RoomDatabase.Builder<>(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "greetings.db"
                    ).build();
                }
            }
        }
        return instance;
    }
}
