package com.example.guyafro.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.guyafro.data.GooglePlace;

import java.util.ArrayList;

public class SalonViewModel extends ViewModel {

    private final MutableLiveData<ArrayList<GooglePlace>>
            salons = new MutableLiveData<>();

    public MutableLiveData<ArrayList<GooglePlace>>
    getSalons() {

        return salons;
    }

    public void setSalons(
            ArrayList<GooglePlace> nouveauxSalons) {

        salons.postValue(nouveauxSalons);
    }
}