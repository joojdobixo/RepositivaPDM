package com.example.repositivapdm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FactsActivity extends AppCompatActivity {
    private TextView titulo, fato;
    private Button favoritar, voltar;
    private SharedPreferencesHelper preferencias;
    private Fact currentFact;
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_facts);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        preferencias = new SharedPreferencesHelper(this);

        titulo = findViewById(R.id.title);
        fato = findViewById(R.id.fact);
        favoritar = findViewById(R.id.favorite);
        voltar = findViewById(R.id.btVoltar);

        mostrarDados();
        atualizarBotaoFavorito();
        favoritar();
        voltar();
    }

    public void mostrarDados(){
        currentFact = (Fact) getIntent().getSerializableExtra("dados_fact");

        if (currentFact != null) {
            titulo.setText(currentFact.getTitle());
            fato.setText(currentFact.getFact());

            // Verificar se já é favorito
            isFavorite = preferencias.isFavorite(currentFact);
            atualizarBotaoFavorito();
        }
    }

    private void atualizarBotaoFavorito() {
        if (isFavorite) {
            favoritar.setText("Remover Favorito");
            //favoritar.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
        } else {
            favoritar.setText("Favoritar");
            //favoritar.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
        }
    }

    public void voltar(){
        voltar.setOnClickListener(v-> finish());
    }

    public void favoritar(){
        favoritar.setOnClickListener(v-> {
            if (currentFact == null) return;

            if (isFavorite) {
                preferencias.removeFavorite(currentFact);
                Toast.makeText(this, "Fato removido dos favoritos", Toast.LENGTH_SHORT).show();
            } else {
                preferencias.addFavorite(currentFact);
                Toast.makeText(this, "Fato favoritado!", Toast.LENGTH_SHORT).show();
            }
            isFavorite = !isFavorite;
            atualizarBotaoFavorito();
        });
    }
}