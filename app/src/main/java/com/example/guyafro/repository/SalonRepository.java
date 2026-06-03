package com.example.guyafro.repository;

import com.example.guyafro.data.GooglePlace;
import com.example.guyafro.service.PlacesService;

import java.util.ArrayList;

public class SalonRepository {

    private static SalonRepository instance;

    private SalonRepository() {
    }

    public static SalonRepository getInstance() {

        if (instance == null) {
            instance = new SalonRepository();
        }

        return instance;
    }

    public ArrayList<GooglePlace> rechercherSalons(
            String ville,
            String style) {

        return PlacesService.rechercherSalons(
                ville,
                style
        );
    }
}