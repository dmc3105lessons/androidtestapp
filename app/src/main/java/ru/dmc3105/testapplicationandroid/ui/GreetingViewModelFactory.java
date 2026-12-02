package ru.dmc3105.testapplicationandroid.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ru.dmc3105.testapplicationandroid.data.GreetingRepository;

public class GreetingViewModelFactory implements ViewModelProvider.Factory {
    private final GreetingRepository repository;

    public GreetingViewModelFactory(GreetingRepository repository) {
        this.repository = repository;
    }

    @SuppressWarnings("unchecked")
    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(GreetingViewModel.class)) {
            return (T) new GreetingViewModel(repository);
        }
        throw new RuntimeException();
    }
}
