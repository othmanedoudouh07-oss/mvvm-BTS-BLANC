package com.example.mvvm_note.domain;

public class SeanceChecker {

    /**
     * Vérifie si la séance sur terre est maintenue.
     * Qualité de l'air : Bon (1) ou Correct (2)
     * Température : au moins 5 °C
     */
    public static boolean estSeanceTerreMaintenue(int aqi, double temperature) {
        boolean qualiteAirOk = (aqi == 1 || aqi == 2);
        boolean temperatureOk = (temperature >= 5.0);
        return qualiteAirOk && temperatureOk;
    }

    /**
     * Vérifie si la séance sur eau est maintenue.
     * Qualité de l'air : Bon (1) ou Correct (2)
     * Température : au moins 10 °C
     */
    public static boolean estSeanceEauMaintenue(int aqi, double temperature) {
        boolean qualiteAirOk = (aqi == 1 || aqi == 2);
        boolean temperatureOk = (temperature >= 10.0);
        return qualiteAirOk && temperatureOk;
    }
}