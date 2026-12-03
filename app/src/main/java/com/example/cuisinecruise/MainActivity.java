package com.example.cuisinecruise;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private static final String DEMO_SIGNED_IN = "demo_signed_in";

    void setDemoSignedIn(boolean signedIn) {
        getPreferences(MODE_PRIVATE)
                .edit()
                .putBoolean(DEMO_SIGNED_IN, signedIn)
                .apply();

        showScreenForSession();
    }

    private void showScreenForSession() {
        boolean signedIn = getPreferences(MODE_PRIVATE)
                .getBoolean(DEMO_SIGNED_IN, false);

        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                        R.id.main,
                        signedIn ? HomeFragment.class : LoginFragment.class,
                        null
                )
                .commit();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            showScreenForSession();
        }
    }

}