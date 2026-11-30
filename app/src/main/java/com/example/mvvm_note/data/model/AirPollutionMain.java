package com.example.mvvm_note.data.model;


import com.squareup.moshi.Json;

public class AirPollutionMain {

    @Json(name = "aqi")
    private int aqi;

    public int getAqi() {
        return aqi;
    }
}
