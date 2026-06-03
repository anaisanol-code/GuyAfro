package com.example.guyafro.ui.result;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.guyafro.R;
import com.example.guyafro.data.GooglePlace;
import com.example.guyafro.injection.ViewModelFactory;
import com.example.guyafro.viewmodel.SalonViewModel;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.HashMap;
import java.util.ArrayList;

public class ResultFragment extends Fragment
        implements OnMapReadyCallback {
    private final HashMap<String, View>
            cartesSalons = new HashMap<>();
    private String ville;
    private String style;

    private GoogleMap mMap;

    private LinearLayout resultContainer;

    private SalonViewModel salonViewModel;

    public ResultFragment() {
    }

    public static ResultFragment newInstance(
            String ville,
            String style) {

        ResultFragment fragment =
                new ResultFragment();

        Bundle args = new Bundle();

        args.putString("VILLE", ville);
        args.putString("STYLE", style);

        fragment.setArguments(args);

        return fragment;
    }

    @Override
    public void onCreate(
            Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        if (getArguments() != null) {

            ville =
                    getArguments()
                            .getString("VILLE");

            style =
                    getArguments()
                            .getString("STYLE");
        }
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_result,
                container,
                false
        );

        resultContainer =
                view.findViewById(
                        R.id.resultContainer
                );

        salonViewModel =
                new ViewModelProvider(
                        requireActivity(),
                        ViewModelFactory.getInstance()
                ).get(SalonViewModel.class);

        SupportMapFragment mapFragment =
                SupportMapFragment.newInstance();

        getChildFragmentManager()
                .beginTransaction()
                .replace(
                        R.id.mapContainer,
                        mapFragment
                )
                .commit();

        mapFragment.getMapAsync(this);

        observerSalons();

        return view;
    }

    private void observerSalons() {

        salonViewModel
                .getSalons()
                .observe(
                        getViewLifecycleOwner(),
                        this::afficherSalons
                );
    }

    private void afficherSalons(

            ArrayList<GooglePlace> salons) {

        resultContainer.removeAllViews();

        if (salons == null
                || salons.isEmpty()) {

            TextView vide =
                    new TextView(
                            requireContext()
                    );

            vide.setText(
                    "Aucun salon trouvé"
            );

            vide.setTextSize(20);

            resultContainer.addView(vide);

            return;
        }

        LatLng premierSalon = null;

        if (mMap != null) {
            mMap.clear();
        }

        for (GooglePlace salon : salons) {

            View card =
                    getLayoutInflater().inflate(
                            R.layout.item_salon,
                            resultContainer,
                            false
                    );

            TextView nom =
                    card.findViewById(
                            R.id.salonName
                    );

            TextView adresse =
                    card.findViewById(
                            R.id.salonAddress
                    );

            TextView note =
                    card.findViewById(
                            R.id.salonRating
                    );

            android.widget.Button itineraire =
                    card.findViewById(
                            R.id.btnRoute
                    );

            nom.setText(
                    salon.getNom()
            );

            adresse.setText(
                    "📍 " + salon.getAdresse()
            );

            note.setText(
                    "⭐ " + salon.getNote()
            );

            itineraire.setOnClickListener(v -> {

                String uri =
                        "google.navigation:q="
                                + salon.getLatitude()
                                + ","
                                + salon.getLongitude();

                android.content.Intent intent =
                        new android.content.Intent(
                                android.content.Intent.ACTION_VIEW,
                                android.net.Uri.parse(uri)
                        );

                intent.setPackage(
                        "com.google.android.apps.maps"
                );

                startActivity(intent);
            });

            resultContainer.addView(card);

            LatLng position =
                    new LatLng(
                            salon.getLatitude(),
                            salon.getLongitude()
                    );

            if (mMap != null) {

                mMap.addMarker(
                        new MarkerOptions()
                                .position(position)
                                .title(
                                        salon.getNom()
                                )
                );
            }

            if (premierSalon == null) {
                premierSalon = position;
            }
        }

        if (mMap != null
                && premierSalon != null) {

            mMap.moveCamera(
                    CameraUpdateFactory
                            .newLatLngZoom(
                                    premierSalon,
                                    13
                            )
            );
        }
    }

    @Override
    public void onMapReady(
            GoogleMap googleMap) {

        mMap = googleMap;

        mMap.setOnMarkerClickListener(marker -> {

            String nomSalon =
                    marker.getTitle();

            View card =
                    cartesSalons.get(
                            nomSalon
                    );

            if (card != null) {

                card.setScaleX(1.05f);
                card.setScaleY(1.05f);

                card.animate()
                        .setDuration(300)
                        .start();

                card.post(() ->
                        card.requestFocus()
                );
            }

            return false;
        });

        ArrayList<GooglePlace> salons =
                salonViewModel
                        .getSalons()
                        .getValue();

        if (salons != null) {
            afficherSalons(salons);
        }
    }
}