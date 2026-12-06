package ru.dmc3105.testapplicationandroid.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface GreetingDao {
    @Query("SELECT * FROM greetings ORDER BY createdAt DESC")
    LiveData<List<GreetingRecord>> observeAll();

    @Insert
    void insert(GreetingRecord record);

    @Query("DELETE FROM greetings")
    void deleteAll();
}
