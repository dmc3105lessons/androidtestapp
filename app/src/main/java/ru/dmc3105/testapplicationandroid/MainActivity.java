package ru.dmc3105.testapplicationandroid;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.dmc3105.testapplicationandroid.ui.GreetingAdapter;
import ru.dmc3105.testapplicationandroid.ui.GreetingViewModel;
import ru.dmc3105.testapplicationandroid.ui.GreetingViewModelFactory;

public class MainActivity extends AppCompatActivity {
    private EditText nameInput;
    private TextView greetingText;
    private TextView tapsText;
    private GreetingViewModel viewModel;
    private RecyclerView historyList;
    private TextView emptyText;
    private GreetingAdapter adapter;

    private AlertDialog confirmDialog;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), MainActivity::onApplyWindowInsets);

        nameInput = findViewById(R.id.nameInput);
        greetingText = findViewById(R.id.greetingText);
        tapsText = findViewById(R.id.tapsText);
        historyList = findViewById(R.id.historyList);
        emptyText = findViewById(R.id.emptyText);
        var app = (GreetingApp) getApplication();
        viewModel = new ViewModelProvider(this, new GreetingViewModelFactory(app.getRepository()))
                .get(GreetingViewModel.class);

        adapter = new GreetingAdapter();
        historyList.setLayoutManager(new LinearLayoutManager(this));
        historyList.setAdapter(adapter);

        findViewById(R.id.resetButton).setOnClickListener(v -> viewModel.askReset());
        findViewById(R.id.greetButton).setOnClickListener(v -> viewModel.greet());

        nameInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                viewModel.onDraftChanged(s.toString());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });

        viewModel.getLastName().observe(this, name ->
                greetingText.setText(name == null || name.isEmpty()
                ? ""
                : getString(R.string.greeting, name)));

        viewModel.getTaps().observe(this, taps ->
                tapsText.setText(getString(R.string.taps, taps)));

        viewModel.getConfirmResetVisible().observe(this, visible -> {
            if (Boolean.TRUE.equals(visible)){
                showConfirmDialog();
            }
        });

        viewModel.getNameError().observe(this, error -> {
            if (Boolean.TRUE.equals(error)) {
                nameInput.setError(getString(R.string.name_error));
                nameInput.setText("");
            }
        });

        viewModel.getHistory().observe(this, records -> {
            adapter.submitList(records, () -> {
                Log.d("test", "List committed");
                Log.d("test", "Item count: " + adapter.getItemCount());
            });

            boolean empty = records == null || records.isEmpty();
            emptyText.setVisibility(empty ? VISIBLE : GONE);
            historyList.setVisibility(!empty ? VISIBLE : GONE);
        });
    }

    private void showConfirmDialog()
    {
        confirmDialog = new AlertDialog.Builder(this)
                .setMessage(R.string.reset_confirm)
                .setPositiveButton(R.string.reset_yes,
                        (dialog, which) -> viewModel.reset())
                .setNegativeButton(R.string.reset_no,
                        (dialog, which) -> viewModel.cancelReset())
                .show();
    }

    private static WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsets) {
        Insets insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
        );
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (confirmDialog != null)
            confirmDialog.dismiss();
    }
}
