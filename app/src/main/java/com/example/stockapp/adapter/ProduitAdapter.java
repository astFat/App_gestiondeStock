package com.example.stockapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.stockapp.R;
import com.example.stockapp.model.Produit;

import java.util.ArrayList;
import java.util.List;

public class ProduitAdapter extends RecyclerView.Adapter<ProduitAdapter.ViewHolder> {

    private List<Produit> produits = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produit, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Produit p = produits.get(position);
        holder.nom.setText(p.nom);
        holder.quantite.setText("Qté : " + p.quantite);
    }

    @Override
    public int getItemCount() {
        return produits.size();
    }

    public void setProduits(List<Produit> liste) {
        produits = liste;
        notifyDataSetChanged();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView nom, quantite;

        ViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.txtNom);
            quantite = itemView.findViewById(R.id.txtQuantite);
        }
    }
}
