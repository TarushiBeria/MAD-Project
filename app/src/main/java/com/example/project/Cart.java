package com.example.project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Cart extends AppCompatActivity {

    private RecyclerView cartRecyclerView;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItemList;
    SharedPreferences sharedPreferences;
    private String currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Get current user's ID from SharedPreferences
        sharedPreferences = getSharedPreferences("Name", Context.MODE_PRIVATE);
        currentUserId = sharedPreferences.getString("ID", "");

        if (currentUserId.isEmpty()) {
            Toast.makeText(this, "Please log in to view your cart.", Toast.LENGTH_LONG).show();
            finish(); // Close the activity if no user is logged in
            return;
        }

        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        String userName = sharedPreferences.getString("name", "Guest");
        int role = sharedPreferences.getInt("role",-1);

        // Initialize views
        cartRecyclerView = findViewById(R.id.recyclerView);
//        tvTotalPrice = findViewById(R.id.tv_total_price);
        cartItemList = new ArrayList<>();

        // Setup RecyclerView
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(this, cartItemList);
        cartRecyclerView.setAdapter(cartAdapter);

        // Load cart items from Firebase
        loadCartItems();
        // Call the method to fetch and display data
    }

    private void loadCartItems() {
        DatabaseReference cartRef = FirebaseDatabase.getInstance().getReference("cartobj");

        Query userCartQuery = cartRef.orderByChild("user_id").equalTo(currentUserId);

        userCartQuery.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                cartItemList.clear();
                double totalPrice = 0.0;

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    CartItem cartItem = snapshot.getValue(CartItem.class);
                    if (cartItem != null) {
                        cartItem.setKey(snapshot.getKey());
                        cartItemList.add(cartItem);
                    }
                }
                cartAdapter.setItems(cartItemList);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(Cart.this, "Failed to load cart.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void go_to_profile(View view) {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        if(isLoggedIn == true){
            Intent intent = new Intent(Cart.this, Normal_Profile.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(Cart.this, Login_profile.class);
            startActivity(intent);
        }
    }

    public void go_to_home(View view) {
        Intent intent = new Intent(Cart.this, MainActivity.class);
        startActivity(intent);
    }
}
