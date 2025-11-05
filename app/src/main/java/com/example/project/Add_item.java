package com.example.project;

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

public class Add_item extends AppCompatActivity {

    EditText item_name, category, price, qty;
    Button add_item;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        item_name = findViewById(R.id.editTextText5);
        category = findViewById(R.id.editTextText6);
        price = findViewById(R.id.editTextText7);
        qty = findViewById(R.id.editTextText8);
        add_item = findViewById(R.id.button12);

        add_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HashMap<String, Object> item = new HashMap<>();
                item.put("item_name", item_name.getText().toString());
                item.put("price", Double.parseDouble(price.getText().toString()));
                item.put("qty", Integer.parseInt(qty.getText().toString()));
                item.put("category", category.getText().toString());

                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference itemobj = database.getReference("itemobj");

                String key = itemobj.push().getKey();
                item.put("key",key);

                item_name.getText().clear();
                category.getText().clear();

                Toast.makeText(Add_item.this, "Item Added Successfully", Toast.LENGTH_LONG).show();

                itemobj.child(key).setValue(item).addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {

                    }
                });
            }
        });
    }
}