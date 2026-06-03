package com.example.guyafro.ui.welcome;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.guyafro.R;
import com.example.guyafro.databinding.FragmentWelcomeBinding;
import com.example.guyafro.ui.search.SearchFragment;

public class WelcomeFragment extends Fragment {

    private FragmentWelcomeBinding binding;

    public WelcomeFragment() {
    }

    public static WelcomeFragment newInstance() {
        return new WelcomeFragment();
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        binding = FragmentWelcomeBinding.inflate(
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

        binding.playButton.setEnabled(false);

        binding.usernameEditText.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {

                        binding.playButton.setEnabled(
                                !s.toString()
                                        .trim()
                                        .isEmpty()
                        );
                    }
                }
        );

        binding.playButton.setOnClickListener(v -> {

            String prenom =
                    binding.usernameEditText
                            .getText()
                            .toString();

            SearchFragment searchFragment =
                    SearchFragment.newInstance(
                            prenom
                    );

            getParentFragmentManager()
                    .beginTransaction()
                    .replace(
                            R.id.fragment_container_view,
                            searchFragment
                    )
                    .addToBackStack(null)
                    .commit();
        });
    }

    @Override
    public void onDestroyView() {

        super.onDestroyView();

        binding = null;
    }
}