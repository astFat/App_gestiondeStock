package com.example.stockapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import com.example.stockapp.R;
import com.example.stockapp.adapter.ProduitAdapter;
import com.example.stockapp.database.AppDatabase;
import com.example.stockapp.dao.ProduitDao;
import com.example.stockapp.model.Produit;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText editNom, editQuantite;
    Button btnAjouter;
    RecyclerView recycler;

    ProduitAdapter adapter = new ProduitAdapter();
    ProduitDao produitDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNom = findViewById(R.id.editNom);
        editQuantite = findViewById(R.id.editQuantite);
        btnAjouter = findViewById(R.id.btnAjouter);
        recycler = findViewById(R.id.recyclerProduits);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        produitDao = AppDatabase.getInstance(this).produitDao();

        chargerProduits();

        btnAjouter.setOnClickListener(v -> {
            String nom = editNom.getText().toString();
            int qte = Integer.parseInt(editQuantite.getText().toString());

            Produit p = new Produit(nom, qte);

            new Thread(() -> {
                produitDao.insert(p);
                runOnUiThread(this::chargerProduits);
            }).start();
        });
    }

    private void chargerProduits() {
        new Thread(() -> {
            List<Produit> produits = produitDao.getAll();
            runOnUiThread(() -> adapter.setProduits(produits));
        }).start();
    }
}
