package com.example.project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button home, cart, profile, orders;
    FloatingActionButton btn;

    SharedPreferences sharedPreferences;

    private RecyclerView recyclerView;
    // ⭐ Re-added the ItemAdapter declaration
    private ItemAdapter itemAdapter;

    // Changed to ArrayList<Item> for consistency with adapter constructor
    private ArrayList<Item> itemList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // CRITICAL FIX: Initialize itemList BEFORE creating the adapter
        itemList = new ArrayList<>();

        // Initialize the ItemAdapter
        itemAdapter = new ItemAdapter(this, itemList);
        recyclerView.setAdapter(itemAdapter);

        // 2. Set up Firebase reference
        databaseReference = FirebaseDatabase.getInstance().getReference("itemobj");

        // 3. Read data from Firebase and update the adapter
        readItemsFromFirebase();

        sharedPreferences = getSharedPreferences("Name", MODE_PRIVATE);

        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        String userName = sharedPreferences.getString("name", "Guest");
        int role = sharedPreferences.getInt("role",-1);

        Toast.makeText(this, String.valueOf(isLoggedIn)+" "+String.valueOf(userName), Toast.LENGTH_LONG).show();

        home = findViewById(R.id.button6);
        cart = findViewById(R.id.button);
        profile = findViewById(R.id.button2);
        btn = findViewById(R.id.floatingActionButton);

        if(isLoggedIn && (role == 1 || role == 2)){
            btn.setVisibility(View.VISIBLE);
        }
    }

    private void readItemsFromFirebase() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                itemList.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {

                    // Safely map to Item object to avoid NullPointerException
                    Item item = snapshot.getValue(Item.class);

                    if (item != null) {
                        // Manually set the key (if needed by your Item model)
                        item.setKey(snapshot.getKey());
                        itemList.add(item);
                        // Removed the repeated Toast for every item to avoid spamming the user
                    }
                }
                // Correctly notify the adapter that the list content has changed
                itemAdapter.setItems(itemList);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.w("MainActivity", "Failed to read value.", error.toException());
            }
        });
    }

    public void go_to_cart(View view) {
        int role = sharedPreferences.getInt("role",-1);
        if(role == 0){
            Intent intent = new Intent(MainActivity.this, Cart.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(MainActivity.this, Admin_Cart.class);
            startActivity(intent);
        }
    }

    public void go_to_profile(View view) {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        if(isLoggedIn == true){
            Intent intent = new Intent(MainActivity.this, Normal_Profile.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(MainActivity.this, Login_profile.class);
            startActivity(intent);
        }
    }
    public void go_to_add_item(View view) {
        Intent intent = new Intent(MainActivity.this, Add_item.class);
        startActivity(intent);
    }
}