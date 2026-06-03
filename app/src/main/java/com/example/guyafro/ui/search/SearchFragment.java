package com.example.guyafro.ui.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.guyafro.R;
import com.example.guyafro.databinding.FragmentSearchBinding;
import com.example.guyafro.ui.result.MapFragment;
import com.example.guyafro.ui.result.ResultFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.guyafro.data.GooglePlace;
import com.example.guyafro.injection.ViewModelFactory;
import com.example.guyafro.service.PlacesService;
import com.example.guyafro.viewmodel.SalonViewModel;

import java.util.ArrayList;
public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;

    private String prenom;
    private SalonViewModel salonViewModel;
    public SearchFragment() {
    }

    public static SearchFragment newInstance(
            String prenom) {

        SearchFragment fragment =
                new SearchFragment();

        Bundle args = new Bundle();

        args.putString(
                "PRENOM",
                prenom
        );

        fragment.setArguments(args);

        return fragment;
    }

    @Override

    public void onCreate(
            Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        salonViewModel =
                new ViewModelProvider(
                        requireActivity(),
                        ViewModelFactory.getInstance()
                ).get(SalonViewModel.class);

        if (getArguments() != null) {

            prenom =
                    getArguments()
                            .getString(
                                    "PRENOM"
                            );
        }
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        binding =
                FragmentSearchBinding.inflate(
                        inflater,
                        container,
                        false
                );

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(
            View view,
            Bundle savedInstanceState) {

        super.onViewCreated(
                view,
                savedInstanceState
        );

        binding.welcomeText.setText(
                "Bienvenue "
                        + prenom
                        + " 💫"
        );

        String[] villes = {
                "Cayenne",
                "Kourou",
                "Matoury",
                "Macouria"
        };

        String[] styles = {
                "Tresses",
                "Braids",
                "Locks",
                "Perruques",
                "Soins capillaires",
                "Coupe homme"
        };

        ArrayAdapter<String> villeAdapter =
                new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        villes
                );

        villeAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.citySpinner.setAdapter(
                villeAdapter
        );

        ArrayAdapter<String> styleAdapter =
                new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        styles
                );

        styleAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.styleSpinner.setAdapter(
                styleAdapter
        );

        binding.searchButton.setOnClickListener(v -> {

            String ville =
                    binding.citySpinner
                            .getSelectedItem()
                            .toString();

            String style =
                    binding.styleSpinner
                            .getSelectedItem()
                            .toString();

            new Thread(() -> {

                ArrayList<GooglePlace> salons =
                        PlacesService.rechercherSalons(
                                ville,
                                style
                        );

                salonViewModel.setSalons(
                        salons
                );

                requireActivity()
                        .runOnUiThread(() -> {

                            ResultFragment resultFragment =
                                    ResultFragment.newInstance(
                                            ville,
                                            style
                                    );

                            getParentFragmentManager()
                                    .beginTransaction()
                                    .replace(
                                            R.id.fragment_container_view,
                                            resultFragment
                                    )
                                    .addToBackStack(null)
                                    .commit();
                        });

            }).start();
        });

        binding.mapButton.setOnClickListener(v -> {

            String ville =
                    binding.citySpinner
                            .getSelectedItem()
                            .toString();

            String style =
                    binding.styleSpinner
                            .getSelectedItem()
                            .toString();

            MapFragment mapFragment =
                    MapFragment.newInstance(
                            ville,
                            style
                    );

            FragmentManager fragmentManager =
                    getParentFragmentManager();

            FragmentTransaction transaction =
                    fragmentManager.beginTransaction();

            transaction.replace(
                    R.id.fragment_container_view,
                    mapFragment
            );

            transaction.addToBackStack(
                    null
            );

            transaction.commit();
        });
    }

    @Override
    public void onDestroyView() {

        super.onDestroyView();

        binding = null;
    }
}