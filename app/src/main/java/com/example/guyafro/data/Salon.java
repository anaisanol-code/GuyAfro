package com.example.guyafro.data;

public class Salon {

    private String nom;
    private String ville;
    private String style;
    private double latitude;
    private double longitude;

    public Salon(String nom,
                 String ville,
                 String style,
                 double latitude,
                 double longitude) {

        this.nom = nom;
        this.ville = ville;
        this.style = style;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public String getStyle() {
        return style;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}