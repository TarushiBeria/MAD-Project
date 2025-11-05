package com.example.project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Normal_Profile extends AppCompatActivity {

    TextView name, phone, pass;
    SharedPreferences sharedPreferences;
    Button add_person,logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_normal_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sharedPreferences = getSharedPreferences("Name", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        String userName = sharedPreferences.getString("name", "Guest");
        Long phonee = sharedPreferences.getLong("phone",0);
        String password = sharedPreferences.getString("pass","");
        int role = sharedPreferences.getInt("role",-1);

        name = findViewById(R.id.textView3);
        phone = findViewById(R.id.textView5);
        pass = findViewById(R.id.textView7);
        add_person = findViewById(R.id.button7);
        logout = findViewById(R.id.button8);

        name.setText("Name: "+userName);
        phone.setText("Phone Number: "+phonee.toString());
        pass.setText("Password: "+password);

        if(role == 2){
            add_person.setVisibility(View.VISIBLE);
        }

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.putBoolean("isLoggedIn",false);
                editor.putString("name","Guest");
                editor.putLong("phonee",0);
                editor.putString("pass","");
                editor.putString("ID","");
                editor.putInt("role",-1);

                editor.apply();

                Toast.makeText(Normal_Profile.this,"Logged Out Successfully",Toast.LENGTH_LONG).show();

                Intent intent = new Intent(Normal_Profile.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
    public void go_to_home(View view) {
        Intent intent = new Intent(Normal_Profile.this, MainActivity.class);
        startActivity(intent);
    }

    public void go_to_cart(View view) {
        int role = sharedPreferences.getInt("role",-1);
        if(role == 0){
            Intent intent = new Intent(Normal_Profile.this, Cart.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(Normal_Profile.this, Admin_Cart.class);
            startActivity(intent);
        }
    }

    public void go_to_login(View view) {
        Intent intent = new Intent(Normal_Profile.this, Login_profile.class);
        startActivity(intent);
    }

    public void add_person(View view) {
        Intent intent = new Intent(Normal_Profile.this, Add_person.class);
        startActivity(intent);
    }
}