package com.example.repositivapdm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private Button botaoID;
    private Button botaoAleatorio;
    private EditText edBuscarPorID;
    private RecyclerView recycleViewFavoritos;
    private SharedPreferencesHelper preferencias;
    private AdaptadorFavoritos adaptador;
    private ApiResponse api;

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

        preferencias = new SharedPreferencesHelper(this);

        botaoID = findViewById(R.id.btBuscarPorID);
        botaoAleatorio = findViewById(R.id.btGerarFatoAleatorio);
        edBuscarPorID = findViewById(R.id.edBuscarPorID);
        recycleViewFavoritos = findViewById(R.id.recycleViewFavoritos);

        configurarCliques();
        configurarRecyclerView();

        api = RetrofitClient.getCliente().create(ApiResponse.class);
    }

    private void configurarRecyclerView() {
        adaptador = new AdaptadorFavoritos(new ArrayList<>());
        recycleViewFavoritos.setLayoutManager(new LinearLayoutManager(this));
        recycleViewFavoritos.setAdapter(adaptador);

        //clique simples -> abrir fato
        adaptador.setOnItemClickListener(fact -> {
            abrirFato(fact);
        });

        //clique longo -> apagar
        adaptador.setOnItemLongClickListener(this::mostrarDialogoRemoverFavorito);

        carregarFavoritos();
    }

    private void abrirFato(Fact fact) {
        Intent intent = new Intent(MainActivity.this, FactsActivity.class);
        intent.putExtra("dados_fact", fact);
        startActivity(intent);
    }

    private void mostrarDialogoRemoverFavorito(Fact fact) {
        new AlertDialog.Builder(this)
                .setTitle("Remover Favorito")
                .setMessage("Deseja remover \"" + fact.getTitle() + "\" dos favoritos?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    removerFavorito(fact);
                })
                .setNegativeButton("Não", null)
                .show();
    }

    private void removerFavorito(Fact fact) {
        preferencias.removeFavorite(fact);
        carregarFavoritos();
        Toast.makeText(this, "Fato removido dos favoritos", Toast.LENGTH_SHORT).show();
    }

    private void carregarFavoritos() {
        if (preferencias != null && adaptador != null) {
            List<Fact> favoritos = preferencias.getFavorites();
            adaptador.atualizarLista(favoritos);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarFavoritos();
    }

    public void trocarTela(Fact fact) {
        Intent intent = new Intent(MainActivity.this, FactsActivity.class);
        intent.putExtra("dados_fact", fact);
        startActivity(intent);
    }

    public void configurarCliques() {
        botaoID.setOnClickListener(v -> bucarPorID());
        botaoAleatorio.setOnClickListener(v -> buscarAleatorio());
    }

    public void bucarPorID() {
        String id = edBuscarPorID.getText().toString().trim();
        Call<Fact> chamada = api.getFact(id);
        chamada.enqueue(new Callback<Fact>() {
            @Override
            public void onResponse(Call<Fact> call, Response<Fact> resposta) {
                if (resposta.isSuccessful() && resposta.body() != null) {
                    Fact fact = resposta.body();
                    trocarTela(fact);
                } else {
                    edBuscarPorID.setError("Fato não encontrado");
                }
            }

            @Override
            public void onFailure(Call<Fact> call, Throwable t) {
                edBuscarPorID.setError("Erro: " + t.getMessage());
            }
        });
    }

    public void buscarAleatorio() {
        Call<Fact> chamada = api.getRandomFact();
        chamada.enqueue(new Callback<Fact>() {
            @Override
            public void onResponse(Call<Fact> call, Response<Fact> resposta) {
                if (resposta.isSuccessful() && resposta.body() != null) {
                    Fact fact = resposta.body();
                    trocarTela(fact);
                }
            }

            @Override
            public void onFailure(Call<Fact> call, Throwable t) {
            }
        });
    }
}