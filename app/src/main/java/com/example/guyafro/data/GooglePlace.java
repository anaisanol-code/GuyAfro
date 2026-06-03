package com.example.guyafro.data;

public class GooglePlace {

    private String nom;
    private String adresse;
    private double latitude;
    private double longitude;
    private double note;

    public GooglePlace(
            String nom,
            String adresse,
            double latitude,
            double longitude,
            double note) {

        this.nom = nom;
        this.adresse = adresse;
        this.latitude = latitude;
        this.longitude = longitude;
        this.note = note;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getNote() {
        return note;
    }
}