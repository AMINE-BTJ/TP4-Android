package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.DashboardActivity;
import com.example.myapplication.R;

public class LoginActivity extends AppCompatActivity {
    EditText etLogin, etPassword;
    Button btnLogin;
    private static final String TAG = "LoginActivity"; // Plus simple

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_linear); // Assure-toi que c'est le bon nom de fichier

        // Initialisation
        etLogin = findViewById(R.id.etLogin);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String username = etLogin.getText().toString();
            String password = etPassword.getText().toString();

            // 1. Vérification si les champs sont vides
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Logique de connexion
            if (username.equals("admin") && password.equals("1234")) {
                Log.d(TAG, "Login réussi");

                // 3. Navigation vers le Dashboard (L'étape oubliée !)
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish(); // Pour empêcher de revenir au login avec le bouton retour
            } else {
                Log.d(TAG, "Login échoué");
                Toast.makeText(this, "Identifiants incorrects", Toast.LENGTH_SHORT).show();
            }
        });
    }
}