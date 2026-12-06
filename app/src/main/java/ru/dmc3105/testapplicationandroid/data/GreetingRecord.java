package ru.dmc3105.testapplicationandroid.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.time.LocalTime;

import ru.dmc3105.testapplicationandroid.data.converters.LocalTimeConverter;

@Entity(tableName = "greetings")
@TypeConverters(LocalTimeConverter.class)
public record GreetingRecord (
        @PrimaryKey(autoGenerate = true)
        long id,
        @NonNull
        String name,
        LocalTime createdAt
) {

}
