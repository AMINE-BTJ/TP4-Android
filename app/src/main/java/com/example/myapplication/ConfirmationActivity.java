package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmationActivity extends AppCompatActivity {

    TextView tvResume;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirmation);
        tvResume = findViewById(R.id.tvResume);

        String nom = getIntent().getStringExtra("nomSalle");
        boolean video = getIntent().getBooleanExtra("video", false);
        boolean clim = getIntent().getBooleanExtra("clim", false);
        boolean wifi = getIntent().getBooleanExtra("wifi", false);

        tvResume.setText(
                "Résumé de la réservation :\n\n" +
                        "Nom de la salle : " + nom + "\n" +
                        "Vidéoprojecteur : " + (video ? "Oui" : "Non") + "\n" +
                        "Climatisation : " + (clim ? "Oui" : "Non") + "\n" +
                        "Wi-Fi : " + (wifi ? "Oui" : "Non")
        );
    }
}