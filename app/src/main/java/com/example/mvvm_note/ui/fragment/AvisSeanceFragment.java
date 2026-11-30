package com.example.mvvm_note.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.mvvm_note.data.model.AirPollution;
import com.example.mvvm_note.data.model.Weather;
import com.example.mvvm_note.databinding.FragmentAvisSeanceBinding;
import com.example.mvvm_note.domain.SeanceChecker;
import com.example.mvvm_note.viewmodel.MeteoViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AvisSeanceFragment extends Fragment {

    private FragmentAvisSeanceBinding binding;
    private MeteoViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAvisSeanceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // On partage le même ViewModel que l'écran d'accueil avec requireActivity()
        viewModel = new ViewModelProvider(requireActivity()).get(MeteoViewModel.class);

        // Mettre à jour l'avis dès que la météo ou la qualité de l'air est reçue
        viewModel.getMeteo().observe(getViewLifecycleOwner(), meteo -> evaluerAvis());
        viewModel.getQualiteAir().observe(getViewLifecycleOwner(), qualiteAir -> evaluerAvis());
    }

    private void evaluerAvis() {
        Weather meteo = viewModel.getMeteo().getValue();
        AirPollution qualiteAir = viewModel.getQualiteAir().getValue();

        if (meteo == null || meteo.getMain() == null || qualiteAir == null) {
            binding.textAvisTerre.setText("Données non disponibles");
            binding.textAvisEau.setText("Données non disponibles");
            return;
        }

        double temperature = meteo.getMain().getTemperature();
        int aqi = qualiteAir.getAqi();

        // Utilisation de la logique métier testée de SeanceChecker
        boolean terreMaintenue = SeanceChecker.estSeanceTerreMaintenue(aqi, temperature);
        boolean eauMaintenue = SeanceChecker.estSeanceEauMaintenue(aqi, temperature);

        binding.textAvisTerre.setText(terreMaintenue ? "Maintenue" : "Annulée");
        binding.textAvisEau.setText(eauMaintenue ? "Maintenue" : "Annulée");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}