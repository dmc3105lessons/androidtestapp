package ru.dmc3105.testapplicationandroid.ui;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import ru.dmc3105.testapplicationandroid.data.GreetingRecord;
import ru.dmc3105.testapplicationandroid.R;

public class GreetingAdapter extends ListAdapter<GreetingRecord, GreetingAdapter.Holder> {
    public GreetingAdapter() {
        super(new DiffUtil.ItemCallback<GreetingRecord>() {
            @Override
            public boolean areItemsTheSame(@NonNull GreetingRecord oldItem, @NonNull GreetingRecord newItem) {
                boolean b = oldItem.id() == newItem.id();
                Log.d("test","item same: " + b);
                return b;
            }

            @Override
            public boolean areContentsTheSame(@NonNull GreetingRecord oldItem, @NonNull GreetingRecord newItem) {
                boolean b = oldItem.name().equals(newItem.name()) && oldItem.createdAt().equals(newItem.createdAt());
                Log.d("test","content same: " + b);
                return b;
            }
        });
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_greeting, parent, false);
        Log.d("test", "Create ViewHolder");
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Log.d("test", "Bind position: " + position);
        holder.bind(getItem(position));
    }

    public class Holder extends RecyclerView.ViewHolder {
        private final TextView message;
        private final TextView time;

        public Holder(@NonNull View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.itemMessage);
            time = itemView.findViewById(R.id.itemTime);
        }

        void bind(GreetingRecord record){
            Context context = itemView.getContext();
            message.setText(context.getString(R.string.greeting, record.name()));
            time.setText(record.createdAt().toString());
        }
    }
}
