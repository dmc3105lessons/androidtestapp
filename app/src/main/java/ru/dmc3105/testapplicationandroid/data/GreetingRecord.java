package ru.dmc3105.testapplicationandroid.data;

import java.time.LocalTime;


public record GreetingRecord (
        long id,
        String name,
        LocalTime createdAt
) {

}
