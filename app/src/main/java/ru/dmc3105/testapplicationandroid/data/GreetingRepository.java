package ru.dmc3105.testapplicationandroid.data;

import androidx.lifecycle.MutableLiveData;

import java.util.List;

public interface GreetingRepository {
    int getTaps();
    void saveTaps(int taps);
    String getLastName();
    void saveLastName(String lastName);
    MutableLiveData<List<GreetingRecord>> getHistory();
    void addGreeting(String name);
    void clearHistory();
    void clear();
}
