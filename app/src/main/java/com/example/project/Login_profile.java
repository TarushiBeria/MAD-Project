package com.example.project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Login_profile extends AppCompatActivity {

    EditText name, password, phone;
    Button login;
    ArrayList<Task> userList;

    DatabaseReference databaseRef = FirebaseDatabase.getInstance().getReference("userobj");
    DatabaseReference database = databaseRef.child("key"); // Reference to a specific user

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sharedPreferences = getSharedPreferences("Name",MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        name = findViewById(R.id.editTextText);
        phone = findViewById(R.id.editTextNumber);
        password = findViewById(R.id.editTextTextPassword3);
        login = findViewById(R.id.button7);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                databaseRef.addValueEventListener(new ValueEventListener() {
                    int flag = 0;
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for(DataSnapshot snapshot1 : snapshot.getChildren()){
                            String namee = snapshot1.child("name").getValue().toString();
                            String pass = snapshot1.child("pass").getValue().toString();
                            long phonee = Long.parseLong(snapshot1.child("phone").getValue().toString());
                            if(namee.equals(name.getText().toString()) && pass.equals(password.getText().toString()) && phonee == Long.parseLong(phone.getText().toString())){

                                editor.putString("name",name.getText().toString());
                                editor.putInt("role",Integer.parseInt(snapshot1.child("role").getValue().toString()));
                                editor.putLong("phone",Long.parseLong(phone.getText().toString()));
                                editor.putString("pass",password.getText().toString());
                                editor.putString("ID",snapshot1.child("key").getValue().toString());

                                editor.putBoolean("isLoggedIn", true);

                                editor.apply();

                                Intent intent = new Intent(Login_profile.this, MainActivity.class);
                                startActivity(intent);
                                flag = 1;
                                break;
                            }
                        }
                        if(flag == 0){
                            Toast.makeText(Login_profile.this, "Please enter the correct credentials",Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        // Handle potential errors (e.g., permission denied)
                        Log.w("MainActivity", "Failed to read value.", error.toException());
                    }
                });
            }
        });
    }

    public void go_to_signup(View view) {
        Intent intent = new Intent(Login_profile.this, Profile.class);
        startActivity(intent);
    }

    public void go_to_cart(View view) {
        int role = sharedPreferences.getInt("role",-1);
        if(role == 0){
            Intent intent = new Intent(Login_profile.this, Cart.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(Login_profile.this, Admin_Cart.class);
            startActivity(intent);
        }
    }

    public void go_to_home(View view) {
        Intent intent = new Intent(Login_profile.this, MainActivity.class);
        startActivity(intent);
    }
}