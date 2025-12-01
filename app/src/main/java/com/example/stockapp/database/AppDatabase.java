package com.example.stockapp.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.stockapp.model.Produit;
import com.example.stockapp.dao.ProduitDao;

@Database(entities = {Produit.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ProduitDao produitDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context ctx) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    AppDatabase.class,
                    "stock_db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
