package ru.dmc3105.testapplicationandroid.data.converters;

import androidx.room.TypeConverter;

import java.time.LocalTime;

public class LocalTimeConverter {
    @TypeConverter
    public static Long fromLocalTime(LocalTime time) {
        return time == null ? null : time.toNanoOfDay();
    }

    @TypeConverter
    public static LocalTime toLocalTime(Long time) {
        return time == null ? null : LocalTime.ofNanoOfDay(time);
    }
}
