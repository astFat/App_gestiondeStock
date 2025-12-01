package com.example.stockapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.stockapp.model.Produit;

import java.util.List;

@Dao
public interface ProduitDao {

    @Insert
    void insert(Produit produit);

    @Query("SELECT * FROM produits ORDER BY nom ASC")
    List<Produit> getAll();
}
