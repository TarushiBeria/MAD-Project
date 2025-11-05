package com.example.project;

import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class CartItem {
    public String key;
    public String item_id;
    public String user_id;
    public int qty;

    // Required empty constructor for Firebase
    public CartItem() {
    }

    // --- GETTERS ---
    public String getKey() {
        return key;
    }

    public String getItem_id() {
        return item_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public int getItem_qty(){
        return qty;
    }


    public void setKey(String key) {
        this.key = key;
    }

    public void setItem_id() {
        this.item_id = item_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public void setItem_qty(int item_qty){
        this.qty = item_qty;
    }

}
