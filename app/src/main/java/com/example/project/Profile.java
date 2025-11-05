package com.example.project;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Profile extends AppCompatActivity {
    EditText name, password, confirm_pass, phone;
    Button signup;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name = findViewById(R.id.editTextText2);
        phone = findViewById(R.id.editTextText4);
        password = findViewById(R.id.editTextTextPassword);
        confirm_pass = findViewById(R.id.editTextTextPassword2);
        signup = findViewById(R.id.button9);

        sharedPreferences = getSharedPreferences("Name",MODE_PRIVATE);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String namee = name.getText().toString();
                long phonee = Long.parseLong(phone.getText().toString());
                String pass = password.getText().toString();
                String c_pass = confirm_pass.getText().toString();

                SharedPreferences.Editor editor = sharedPreferences.edit();

                if(pass.equals(c_pass)){
                    HashMap<String, Object> user = new HashMap<>();
                    user.put("name", namee);
                    user.put("phone", phonee);
                    user.put("pass", pass);
                    user.put("role", 0);

                    FirebaseDatabase database = FirebaseDatabase.getInstance();
                    DatabaseReference userobj = database.getReference("userobj");

                    String key = userobj.push().getKey();
                    user.put("key",key);

                    editor.putString("name",name.getText().toString());
                    editor.putInt("role",0);
                    editor.putLong("phone",Long.parseLong(phone.getText().toString()));
                    editor.putString("pass",password.getText().toString());
                    editor.putString("ID",key);

                    editor.putBoolean("isLoggedIn", true);

                    editor.apply();

                    name.getText().clear();
                    phone.getText().clear();
                    password.getText().clear();
                    confirm_pass.getText().clear();

                    Intent intent = new Intent(Profile.this, MainActivity.class);
                    startActivity(intent);

                    userobj.child(key).setValue(user).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {

                        }
                    });
                }
            }
        });
    }

    public void go_to_home(View view) {
        Intent intent = new Intent(Profile.this, MainActivity.class);
        startActivity(intent);
    }

    public void go_to_cart(View view) {
        int role = sharedPreferences.getInt("role",-1);
        if(role == 0){
            Intent intent = new Intent(Profile.this, Cart.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(Profile.this, Admin_Cart.class);
            startActivity(intent);
        }
    }

    public void go_to_login(View view) {
        Intent intent = new Intent(Profile.this, Login_profile.class);
        startActivity(intent);
    }
}