package com.example.mvvm_note.domain;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class SeanceCheckerTest {

    // --- TESTS SEANCE SUR TERRE (Air Bon/Correct ET Temp >= 5°C) ---

    @Test
    public void seanceTerre_maintenue_quandConditionsOk() {
        // Air Bon (1) et temp 15°C -> Maintenue
        assertTrue(SeanceChecker.estSeanceTerreMaintenue(1, 15.0));
        // Air Correct (2) et temp 5.0°C (limite) -> Maintenue
        assertTrue(SeanceChecker.estSeanceTerreMaintenue(2, 5.0));
    }

    @Test
    public void seanceTerre_annulee_quandTempTropBasse() {
        // Air Bon (1) mais temp 4.9°C -> Annulée
        assertFalse(SeanceChecker.estSeanceTerreMaintenue(1, 4.9));
    }

    @Test
    public void seanceTerre_annulee_quandQualiteAirMauvaise() {
        // Air Modéré (3) et temp 20°C -> Annulée
        assertFalse(SeanceChecker.estSeanceTerreMaintenue(3, 20.0));
    }

    // --- TESTS SEANCE SUR EAU (Air Bon/Correct ET Temp >= 10°C) ---

    @Test
    public void seanceEau_maintenue_quandConditionsOk() {
        // Air Correct (2) et temp 10.0°C (limite) -> Maintenue
        assertTrue(SeanceChecker.estSeanceEauMaintenue(2, 10.0));
        // Air Bon (1) et temp 18°C -> Maintenue
        assertTrue(SeanceChecker.estSeanceEauMaintenue(1, 18.0));
    }

    @Test
    public void seanceEau_annulee_quandTempTropBasse() {
        // Air Bon (1) mais temp 9.9°C -> Annulée
        assertFalse(SeanceChecker.estSeanceEauMaintenue(1, 9.9));
    }

    @Test
    public void seanceEau_annulee_quandQualiteAirMauvaise() {
        // Air Médiocre (4) et temp 25°C -> Annulée
        assertFalse(SeanceChecker.estSeanceEauMaintenue(4, 25.0));
    }
}
