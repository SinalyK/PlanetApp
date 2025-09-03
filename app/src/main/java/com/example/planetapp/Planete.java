package com.example.planetapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Planete {
        private String nom;
        private int distance;
        private int imageResId;
        public Planete(String nom, int distance,int imageResId) {
            this.nom = nom;
            this.distance = distance;
            this.imageResId = imageResId;
        }
        public String getNom() {
            return nom;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }
        public int getDistance() {
            return distance;
        }
        public void setDistance(int distance) {
            this.distance = distance;
        }

    public int getImageResId() {
        return imageResId;
    }
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

}
