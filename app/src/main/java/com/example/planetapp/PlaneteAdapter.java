package com.example.planetapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PlaneteAdapter extends
        RecyclerView.Adapter<PlaneteAdapter.PlaneteViewHolder> {
    private final List<Planete> planetes;
    private OnItemLongClickListener longClickListener;
    private final PlaneteAdapter.OnItemClickListener listener;
    public PlaneteAdapter(List<Planete> planetes, PlaneteAdapter.OnItemClickListener
            listener) {
        this.planetes = planetes;
        this.listener = listener;
    }
    @NonNull
    @Override
    public PlaneteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_planete, parent, false);
        return new PlaneteViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull PlaneteViewHolder holder, int position) {
        Planete planete = planetes.get(position);
        holder.nom.setText(planete.getNom());
        holder.distance.setText(planete.getDistance() + " Gm");
        holder.image.setImageResource(planete.getImageResId());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(planete,position));
        //holder.image.setImageResource(planete.getImageResId());
        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(position);
            }
            return true;
        });
    }
    @Override
    public int getItemCount() {
        return planetes.size();
    }
    public interface OnItemClickListener {
        void onItemClick(Planete planete, int position);
    }
    static class PlaneteViewHolder extends RecyclerView.ViewHolder {
        TextView nom, distance;
        ImageView image;
        public PlaneteViewHolder(@NonNull View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.nom);
            distance = itemView.findViewById(R.id.distance);
            image=itemView.findViewById(R.id.image);
        }
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(int position);
    }
}
