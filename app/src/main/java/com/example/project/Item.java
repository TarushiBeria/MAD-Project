package com.example.project;

import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class Item {

    // These variable names MUST match the keys in your HashMap
    public String item_name;
    public String category;
    public String key;
    public double price;
    public int qty;

    // IMPORTANT: A public, no-argument constructor is required by Firebase
    public Item() {
    }

    // --- Getters (already present) ---
    public String getItem_name() {
        return item_name;
    }

    public String getCategory() {
        return category;
    }

    public String getKey() {
        return key;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    // --- Setters (added as requested) ---

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
