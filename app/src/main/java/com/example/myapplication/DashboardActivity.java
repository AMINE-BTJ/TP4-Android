package com.example.myapplication; // Déclaration du package de votre application

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

// La classe principale qui hérite de AppCompatActivity pour les fonctionnalités de base d'Android
public class DashboardActivity extends AppCompatActivity {

    // Déclaration des variables pour les composants graphiques
    Spinner spinnerSalle;
    Button btnManage;

    // Variable pour stocker le type de salle sélectionné par l'utilisateur
    String typeSalle = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dashboard);

        // Liaison des variables Java avec les composants définis dans le XML par leur ID [cite: 446, 447]
        spinnerSalle = findViewById(R.id.spinnerSalle);
        btnManage = findViewById(R.id.btnManage);

        // 1. Définir les données à afficher dans la liste déroulante (Spinner) [cite: 449, 555, 559]
        String[] salles = {"TD", "TP", "Amphi"};

        // 2. Créer un ArrayAdapter : il sert de pont entre les données (tableau) et le Spinner [cite: 467, 542, 556, 562]
        // android.R.layout.simple_spinner_item est un modèle de texte fourni par Android [cite: 468, 563]
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, // Le contexte (cette activité) [cite: 458, 565]
                android.R.layout.simple_spinner_item,
                salles // Les données à afficher [cite: 461, 568]
        );

        // Définir le style de la liste qui apparaît quand on clique sur le Spinner
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // 3. Associer l'Adapter configuré au composant Spinner [cite: 479, 557, 579]
        spinnerSalle.setAdapter(adapter);

        // --- Gestion des Événements ---

        // Événement de sélection : Détecter quand l'utilisateur choisit un élément dans la liste [cite: 417, 485, 584]
        spinnerSalle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Récupère l'élément sélectionné à la position cliquée et le transforme en texte [cite: 491, 503-506]
                typeSalle = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Cette méthode est obligatoire mais reste souvent vide [cite: 514-517]
            }
        });

        // Événement de clic : Détecter quand l'utilisateur appuie sur le bouton "Gérer la salle" [cite: 418, 529]
        btnManage.setOnClickListener(v -> {
            // Création d'un Intent pour naviguer vers la deuxième interface (SalleActivity) [cite: 375, 419, 530-532]
            Intent i = new Intent(DashboardActivity.this, activity_salle.class);

            // Transmettre le choix de la salle à l'activité suivante sous forme de clé/valeur [cite: 533]
            i.putExtra("typeSalle", typeSalle);

            // Démarrer l'activité SalleActivity [cite: 533]
            startActivity(i);
        });
    }
}