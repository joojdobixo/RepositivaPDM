package com.example.repositivapdm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdaptadorFavoritos extends RecyclerView.Adapter<AdaptadorFavoritos.FactViewHolder> {

    private List<Fact> factsList;
    private OnItemClickListener itemClickListener;
    private OnItemLongClickListener itemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(Fact fact);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Fact fact);
    }

    public AdaptadorFavoritos(List<Fact> factsList) {
        this.factsList = new ArrayList<>(factsList);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.itemLongClickListener = listener;
    }

    @NonNull
    @Override
    public FactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_fact, parent, false);
        return new FactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FactViewHolder holder, int position) {
        Fact fact = factsList.get(position);

        if (fact != null) {
            if (fact.getTitle() != null) {
                holder.title.setText(fact.getTitle());
            } else {
                holder.title.setText("Sem título");
            }

            if (fact.getFact() != null) {
                holder.fact.setText(fact.getFact());
            } else {
                holder.fact.setText("Sem conteúdo");
            }
        }

        // Configurar clique simples
        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null && fact != null) {
                itemClickListener.onItemClick(fact);
            }
        });

        // Configurar clique longo
        holder.itemView.setOnLongClickListener(v -> {
            if (itemLongClickListener != null && fact != null) {
                itemLongClickListener.onItemLongClick(fact);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return factsList.size();
    }

    public void atualizarLista(List<Fact> novaLista) {
        this.factsList.clear();
        this.factsList.addAll(novaLista);
        notifyDataSetChanged();
    }

    static class FactViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView fact;

        public FactViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            fact = itemView.findViewById(R.id.tvFact);
        }
    }
}