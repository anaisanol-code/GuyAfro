package com.example.guyafro.injection;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.guyafro.viewmodel.SalonViewModel;

public class ViewModelFactory
        implements ViewModelProvider.Factory {

    private static ViewModelFactory instance;

    public static ViewModelFactory getInstance() {

        if (instance == null) {
            instance = new ViewModelFactory();
        }

        return instance;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(
            @NonNull Class<T> modelClass) {

        return (T) new SalonViewModel();
    }
}