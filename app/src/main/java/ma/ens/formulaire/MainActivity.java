package ma.ens.formulaire;


import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText champIdentite, champMail, champMobile, champAdresse;
    private Spinner listeVilles;
    private Button boutonContinuer;

    private boolean retourDepuisRecap = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        champIdentite = findViewById(R.id.champIdentite);
        champMail = findViewById(R.id.champMail);
        champMobile = findViewById(R.id.champMobile);
        champAdresse = findViewById(R.id.champAdresse);
        listeVilles = findViewById(R.id.listeVilles);
        boutonContinuer = findViewById(R.id.boutonContinuer);

        String[] villesMaroc = {
                "Choisir une ville",
                "Casablanca", "Rabat", "Marrakech", "Fès", "Tanger",
                "Agadir", "Meknès", "Oujda", "Tétouan", "Safi",
                "El Jadida", "Kénitra", "Nador", "Béni Mellal", "Laâyoune"
        };

        ArrayAdapter<String> adaptateurVilles = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                villesMaroc
        );

        adaptateurVilles.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        listeVilles.setAdapter(adaptateurVilles);

        boutonContinuer.setOnClickListener(v -> envoyerProfil());
    }

    private void envoyerProfil() {
        String identite = champIdentite.getText().toString().trim();
        String mail = champMail.getText().toString().trim();
        String mobile = champMobile.getText().toString().trim();
        String adresse = champAdresse.getText().toString().trim();
        String ville = listeVilles.getSelectedItem().toString();

        if (identite.isEmpty()) {
            champIdentite.setError("Veuillez saisir votre nom");
            return;
        }

        if (mail.isEmpty()) {
            champMail.setError("Veuillez saisir votre email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
            Toast.makeText(this, "Email invalide.", Toast.LENGTH_SHORT).show();
            champMail.setError("Email invalide");
            return;
        }

        if (ville.equals("Choisir une ville")) {
            Toast.makeText(this, "Veuillez choisir une ville", Toast.LENGTH_SHORT).show();
            return;
        }

        retourDepuisRecap = true;

        Intent passage = new Intent(MainActivity.this, RecapActivity.class);
        passage.putExtra("cle_identite", identite);
        passage.putExtra("cle_mail", mail);
        passage.putExtra("cle_mobile", mobile);
        passage.putExtra("cle_adresse", adresse);
        passage.putExtra("cle_ville", ville);

        startActivity(passage);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (retourDepuisRecap) {
            champIdentite.setText("");
            champMail.setText("");
            champMobile.setText("");
            champAdresse.setText("");
            listeVilles.setSelection(0);

            retourDepuisRecap = false;
        }
    }
}