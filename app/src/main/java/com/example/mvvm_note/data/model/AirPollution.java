package com.example.mvvm_note.data.model;


import com.squareup.moshi.Json;

import java.util.List;

public class AirPollution {

    @Json(name = "list")
    private List<AirPollutionItem> list;

    public List<AirPollutionItem> getList() {
        return list;
    }

    public int getAqi() {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        AirPollutionItem premierElement = list.get(0);
        if (premierElement.getMain() == null) {
            return 0;
        }
        return premierElement.getMain().getAqi();
    }

    public String getAqiLabel() {
        int aqi = getAqi();
        switch (aqi) {
            case 1:
                return "Bon";
            case 2:
                return "Correct";
            case 3:
                return "Modéré";
            case 4:
                return "Médiocre";
            case 5:
                return "Très mauvais";
            default:
                return "Inconnu";
        }
    }

    public double getPm25() {
        if (list == null || list.isEmpty()) {
            return 0.0;
        }
        AirPollutionItem premierElement = list.get(0);
        if (premierElement.getComponents() == null) {
            return 0.0;
        }
        return premierElement.getComponents().getPm25();
    }
}


