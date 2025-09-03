package com.example.planetapp;

import android.os.Bundle;
import android.widget.Button;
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
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
        private RecyclerView recyclerView;
        private PlaneteAdapter adapter;
        private List<Planete> listePlanetes;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            recyclerView = findViewById(R.id.recyclerView);
            listePlanetes = initialiserPlanetes();
            adapter = new PlaneteAdapter(listePlanetes, (planete, position) -> {
                Toast.makeText(this, "Clique sur : " + planete.getNom(),
                        Toast.LENGTH_SHORT).show();
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);

            Button btnAjouter = findViewById(R.id.btnAjouter);
            btnAjouter.setOnClickListener(v -> {
                Planete nouvellePlanete = new Planete("Saturne", 1427,R.drawable.earth);
                listePlanetes.add(nouvellePlanete);
                adapter.notifyItemInserted(listePlanetes.size() - 1);
            });

            adapter.setOnItemLongClickListener(position -> {
                //listePlanetes.remove(position);
                //adapter.notifyItemRemoved(position);
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Confirmation")
                        .setMessage("Voulez-vous vraiment supprimer cette planète ?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            listePlanetes.remove(position);
                            adapter.notifyItemRemoved(position);
                            Toast.makeText(MainActivity.this, "Planète supprimée",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Non", null)
                        .show();
            });
        }

    private List<Planete> initialiserPlanetes() {
        return new ArrayList<>(Arrays.asList(
                new Planete("Mercure", 58, R.mipmap.ic_mercure_round),
                new Planete("Vénus", 108, R.mipmap.ic_mercure_round),
                new Planete("Terre", 150, R.mipmap.ic_mercure_round),
                new Planete("Mars", 228, R.mipmap.ic_mercure_round)
        ));
    }
}
