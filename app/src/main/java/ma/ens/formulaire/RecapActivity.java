package ma.ens.formulaire;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RecapActivity extends AppCompatActivity {

    private TextView texteResume;
    private Button boutonRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        texteResume = findViewById(R.id.texteResume);
        boutonRetour = findViewById(R.id.boutonRetour);

        Intent donneesRecues = getIntent();

        String identite = donneesRecues.getStringExtra("cle_identite");
        String mail = donneesRecues.getStringExtra("cle_mail");
        String mobile = donneesRecues.getStringExtra("cle_mobile");
        String adresse = donneesRecues.getStringExtra("cle_adresse");
        String ville = donneesRecues.getStringExtra("cle_ville");

        String resultat =
                "👤 Nom complet : " + valeurPropre(identite) +
                        "\n\n📧 Email : " + valeurPropre(mail) +
                        "\n\n📱 Téléphone : " + valeurPropre(mobile) +
                        "\n\n🏠 Adresse : " + valeurPropre(adresse) +
                        "\n\n📍 Ville : " + valeurPropre(ville);

        texteResume.setText(resultat);

        boutonRetour.setOnClickListener(v -> finish());
    }

    private String valeurPropre(String texte) {
        if (texte == null || texte.trim().isEmpty()) {
            return "Non renseigné";
        }
        return texte.trim();
    }
}