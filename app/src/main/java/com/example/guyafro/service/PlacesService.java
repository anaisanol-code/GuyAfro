package com.example.guyafro.service;

import com.example.guyafro.data.GooglePlace;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class PlacesService {

    private static final String API_KEY =
            "AIzaSyBR0MWllea_XFuN7ybJP02E5Nvh0JPDToA";

    public static ArrayList<GooglePlace> rechercherSalons(
            String ville,
            String style) {

        ArrayList<GooglePlace> resultats =
                new ArrayList<>();

        try {

            String recherche =
                    style
                            + " salon de coiffure afro "
                            + ville
                            + " Guyane";

            String url =
                    "https://maps.googleapis.com/maps/api/place/textsearch/json?query="
                            + recherche.replace(" ", "+")
                            + "&key="
                            + API_KEY;

            OkHttpClient client =
                    new OkHttpClient();

            Request request =
                    new Request.Builder()
                            .url(url)
                            .build();

            Response response =
                    client.newCall(request)
                            .execute();

            String json =
                    response.body().string();

            JSONObject root =
                    new JSONObject(json);

            JSONArray results =
                    root.getJSONArray("results");

            for (int i = 0;
                 i < results.length();
                 i++) {

                JSONObject place =
                        results.getJSONObject(i);

                String nom =
                        place.getString("name");

                String adresse =
                        place.optString(
                                "formatted_address",
                                "Adresse inconnue"
                        );

                double note =
                        place.optDouble(
                                "rating",
                                0
                        );

                JSONObject location =
                        place.getJSONObject("geometry")
                                .getJSONObject("location");

                double lat =
                        location.getDouble("lat");

                double lng =
                        location.getDouble("lng");
                if (!adresse.toLowerCase()
                        .contains(ville.toLowerCase())) {

                    continue;
                }
                resultats.add(
                        new GooglePlace(
                                nom,
                                adresse,
                                lat,
                                lng,
                                note
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resultats;
    }
}