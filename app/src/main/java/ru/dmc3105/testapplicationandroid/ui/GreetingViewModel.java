package ru.dmc3105.testapplicationandroid.ui;

import static android.content.Context.MODE_PRIVATE;

import android.app.Application;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import ru.dmc3105.testapplicationandroid.data.GreetingRecord;
import ru.dmc3105.testapplicationandroid.data.GreetingRepository;
import ru.dmc3105.testapplicationandroid.data.LocalGreetingRepository;

public class GreetingViewModel extends ViewModel {
    private final MutableLiveData<String> lastName = new MutableLiveData<>("");
    private final MutableLiveData<String> draft = new MutableLiveData<>("");
    private final MutableLiveData<Integer> taps = new MutableLiveData<>(0);
    private final MutableLiveData<Boolean> nameError = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> confirmResetVisible = new MutableLiveData<>(false);
    private final GreetingRepository repository;

    public GreetingViewModel(GreetingRepository repository) {
        super();
        this.repository = repository;
        lastName.setValue(repository.getLastName());
        taps.setValue(repository.getTaps());
    }

    public MutableLiveData<String> getLastName() {
        return lastName;
    }

    public MutableLiveData<Integer> getTaps() {
        return taps;
    }

    public MutableLiveData<Boolean> getNameError() {
        return nameError;
    }

    public MutableLiveData<Boolean> getConfirmResetVisible() {
        return confirmResetVisible;
    }


    public LiveData<List<GreetingRecord>> getHistory() {
        return repository.getHistory();
    }

    public void onDraftChanged(String text) {
        draft.setValue(text);
        if (Boolean.TRUE.equals(nameError.getValue()) && text.trim().isBlank())
        {
            nameError.setValue(false);
        }
    }

    public void greet() {
        String name = text(draft).trim();
        if (name.isBlank()) {
            nameError.setValue(true);
            return;
        }
        int next = taps.getValue() == null ? 1 : taps.getValue() + 1;
        taps.setValue(next);
        lastName.setValue(name);
        repository.addGreeting(name);
        repository.saveTaps(taps.getValue());
        repository.saveLastName(lastName.getValue());
    }

    public void askReset() {
        confirmResetVisible.setValue(true);
    }

    public void cancelReset() {
        confirmResetVisible.setValue(false);
    }

    public void reset() {
        confirmResetVisible.setValue(false);
        taps.setValue(0);
        lastName.setValue("");
        draft.setValue("");
        nameError.setValue(false);
        repository.clear();
    }

    private String text(MutableLiveData<String> text) {
        String value = text.getValue();
        return value == null ? "" : value;
    }
}
