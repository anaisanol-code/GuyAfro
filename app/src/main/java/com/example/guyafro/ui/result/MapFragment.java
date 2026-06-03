package com.example.guyafro.ui.result;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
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

import java.util.ArrayList;

public class MapFragment extends Fragment
        implements OnMapReadyCallback {

    private GoogleMap mMap;

    private String ville;
    private String style;

    private SalonViewModel salonViewModel;

    public MapFragment() {
    }

    public static MapFragment newInstance(
            String ville,
            String style) {

        MapFragment fragment =
                new MapFragment();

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
                R.layout.fragment_map,
                container,
                false
        );

        salonViewModel =
                new ViewModelProvider(
                        requireActivity(),
                        ViewModelFactory.getInstance()
                ).get(SalonViewModel.class);

        SupportMapFragment mapFragment =
                (SupportMapFragment)
                        getChildFragmentManager()
                                .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        return view;
    }

    @Override
    public void onMapReady(
            @NonNull GoogleMap googleMap) {

        mMap = googleMap;

        ArrayList<GooglePlace> salons =
                salonViewModel
                        .getSalons()
                        .getValue();

        if (salons == null
                || salons.isEmpty()) {
            return;
        }

        LatLng premierSalon = null;

        for (GooglePlace salon : salons) {

            LatLng position =
                    new LatLng(
                            salon.getLatitude(),
                            salon.getLongitude()
                    );

            mMap.addMarker(
                    new MarkerOptions()
                            .position(position)
                            .title(salon.getNom())
            );

            if (premierSalon == null) {
                premierSalon = position;
            }
        }

        if (premierSalon != null) {

            mMap.moveCamera(
                    CameraUpdateFactory
                            .newLatLngZoom(
                                    premierSalon,
                                    13
                            )
            );
        }
    }
}