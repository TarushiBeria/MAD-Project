package com.example.project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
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

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class Add_person extends AppCompatActivity {

    EditText name, phone;
    Button add;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_person);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name = findViewById(R.id.editTextText3);
        phone = findViewById(R.id.editTextNumber2);
        add = findViewById(R.id.button11);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String namee = name.getText().toString();
                long phonee = Long.parseLong(phone.getText().toString());
                String pass = "pass@123";

                HashMap<String, Object> user = new HashMap<>();
                user.put("name", namee);
                user.put("phone", phonee);
                user.put("pass", pass);
                user.put("role", 1);

                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference userobj = database.getReference("userobj");

                String key = userobj.push().getKey();
                user.put("key",key);

                name.getText().clear();
                phone.getText().clear();

                Toast.makeText(Add_person.this,"New Person Added",Toast.LENGTH_SHORT).show();

                userobj.child(key).setValue(user).addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {

                    }
                });
            }
        });
    }
}