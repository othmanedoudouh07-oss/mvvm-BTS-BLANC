package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

public class AirPollutionComponents {

    @Json(name = "pm2_5")
    private double pm25;

    public double getPm25() {
        return pm25;
    }
}
