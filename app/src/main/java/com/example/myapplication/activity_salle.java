package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

// Interface pour la gestion des équipements d'une salle [cite: 588]
public class activity_salle extends AppCompatActivity {

    // Déclaration des composants graphiques [cite: 615-618]
    EditText etNom;
    SwitchCompat switchVideo;
    CheckBox cbClim, cbWifi;
    Button btnValider;

    // Variables pour stocker l'état des équipements (coché ou non) [cite: 619]
    boolean video = false, clim = false, wifi = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salle); // Liaison avec le XML [cite: 623]

        // Initialisation des composants par leur ID [cite: 624, 645]
        etNom = findViewById(R.id.etNomSalle);
        switchVideo = findViewById(R.id.switchVideo);
        cbClim = findViewById(R.id.cbClim);
        cbWifi = findViewById(R.id.cbWifi);
        btnValider = findViewById(R.id.btnValider);

        // Au départ, on désactive le bouton car le nom est vide [cite: 765, 767]
        btnValider.setEnabled(false);

        // 1. ÉVÉNEMENT DE SAISIE : TextWatcher sur le nom de la salle [cite: 603, 724]
        etNom.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {} // Avant le changement [cite: 729]

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {} // Pendant le changement [cite: 730]

            @Override
            public void afterTextChanged(Editable s) {
                // On active le bouton seulement si le texte n'est pas vide [cite: 731, 765]
                btnValider.setEnabled(s.length() > 0);
            }
        });

        // 2. ÉVÉNEMENTS DE SÉLECTION : OnCheckedChangeListener [cite: 604]

        // Pour le Switch du vidéoprojecteur [cite: 659-662]
        switchVideo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            video = isChecked; // Stocke true si activé, false sinon
        });

        // Pour la CheckBox Climatisation [cite: 665-668]
        cbClim.setOnCheckedChangeListener((buttonView, isChecked) -> {
            clim = isChecked;
        });

        // Pour la CheckBox Wi-Fi [cite: 671-677]
        cbWifi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            wifi = isChecked;
        });

        // 3. ÉVÉNEMENT DE CLIC : Afficher le popup de confirmation [cite: 605, 676]
        btnValider.setOnClickListener(v -> showPopup());
    }

    // Méthode pour créer et afficher l'AlertDialog (Popup) [cite: 682, 770]
    private void showPopup() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmation"); // Titre du popup [cite: 694, 772]
        builder.setMessage("Confirmer la réservation ?"); // Message central [cite: 695, 772]

        // Bouton "Oui" : On valide et on change d'écran [cite: 696, 773]
        builder.setPositiveButton("Oui", (dialog, which) -> {
            Intent i = new Intent(activity_salle.this, ConfirmationActivity.class); // [cite: 697-700]

            // On passe les états des équipements à l'écran final [cite: 704-710]
            i.putExtra("nomSalle", etNom.getText().toString());
            i.putExtra("video", video);
            i.putExtra("clim", clim);
            i.putExtra("wifi", wifi);

            startActivity(i); // Lance l'activité de confirmation [cite: 712]
        });

        // Bouton "Annuler" : On ferme juste le popup [cite: 718, 792]
        builder.setNegativeButton("Annuler", (dialog, which) -> dialog.dismiss());

        builder.show(); // Affiche réellement le popup à l'écran
    }
}