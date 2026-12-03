package com.example.cuisinecruise;
import android.os.Bundle;
import android.view.View;

import androidx.fragment.app.Fragment;

public class LoginFragment extends Fragment {

    public LoginFragment() {
        super(R.layout.fragment_login);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.screen_action).setOnClickListener(v ->
                ((MainActivity) requireActivity()).setDemoSignedIn(true));
    }
}