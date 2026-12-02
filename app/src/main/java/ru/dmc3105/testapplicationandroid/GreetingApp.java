package ru.dmc3105.testapplicationandroid;

import android.app.Application;

import ru.dmc3105.testapplicationandroid.data.GreetingRepository;
import ru.dmc3105.testapplicationandroid.data.LocalGreetingRepository;

public class GreetingApp extends Application {
    private GreetingRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        repository = new LocalGreetingRepository(this);
    }

    public GreetingRepository getRepository() {
        return repository;
    }
}
