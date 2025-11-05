package com.example.project;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList; // Good to keep for List initialization

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder>{

    private final Context context;
    private List<Item> itemList;

    public ItemAdapter(Context context, List<Item> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.your_item_layout, parent, false);
        return new ItemViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = itemList.get(position);

        holder.itemName.setText(item.getItem_name());

        holder.itemPrice.setText(String.format("%.2f", item.getPrice()));

        holder.itemQuantity.setText(String.valueOf(item.getQty()));


        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Details for: " + item.getItem_name(), Toast.LENGTH_SHORT).show();
        });

        holder.addToCartButton.setOnClickListener(v -> {

            SharedPreferences sharedPreferences = context.getSharedPreferences("Name",MODE_PRIVATE);
            String userID = sharedPreferences.getString("ID","");

            if(userID != ""){
                DatabaseReference cartRef = FirebaseDatabase.getInstance().getReference("cartobj");

                cartRef.orderByChild("user_id").equalTo(userID).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        boolean isItemInCart = false;
                        String existingCartItemKey = "";
                        int existingQty = 0;

                        for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                            CartItem cartItem = snapshot.getValue(CartItem.class);
                            if (cartItem != null && cartItem.getItem_id().equals(item.getKey())) {
                                isItemInCart = true;
                                existingCartItemKey = cartItem.getKey();
                                existingQty = cartItem.getItem_qty();
                                break;
                            }
                        }

                        if (isItemInCart) {

                            int avail_qty = item.getQty();

                            int newQty;

                            if(avail_qty > existingQty){
                                newQty = existingQty + 1;
                            }
                            else{
                                newQty = existingQty;
                            }

                            Toast.makeText(context,String.valueOf(existingQty),Toast.LENGTH_LONG).show();
                            cartRef.child(existingCartItemKey).child("qty").setValue(newQty)
                                    .addOnSuccessListener(aVoid -> {
                                        Toast.makeText(context, "Quantity updated in cart", Toast.LENGTH_SHORT).show();
                                    })
                                    .addOnFailureListener(e -> {
                                        Toast.makeText(context, "Failed to update quantity", Toast.LENGTH_SHORT).show();
                                    });
                        }
                        else {
                            HashMap<String, Object> newCartItem = new HashMap<>();
                            newCartItem.put("user_id", userID);
                            newCartItem.put("item_id", item.getKey());
                            newCartItem.put("qty", 1);

                            String newKey = cartRef.push().getKey();
                            newCartItem.put("key", newKey);

                            if (newKey != null) {
                                cartRef.child(newKey).setValue(newCartItem)
                                        .addOnSuccessListener(aVoid -> {
                                            Toast.makeText(context, item.getItem_name() + " added to cart!", Toast.LENGTH_SHORT).show();
                                        })
                                        .addOnFailureListener(e -> {
                                            Toast.makeText(context, "Failed to add item to cart", Toast.LENGTH_SHORT).show();
                                        });
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.e("AddToCart", "Database read failed: " + error.getMessage());
                        Toast.makeText(context, "Error: Could not access the cart.", Toast.LENGTH_SHORT).show();
                    }
                });

            }
            else{
                Toast.makeText(context, "Please Login First", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public void setItems(List<Item> newList) {
        this.itemList = newList;
        notifyDataSetChanged();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {

        TextView itemName;
        TextView itemPrice;
        TextView itemQuantity;
        Button addToCartButton;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);

            itemName = itemView.findViewById(R.id.item_title);

            itemPrice = itemView.findViewById(R.id.item_title5);

            itemQuantity = itemView.findViewById(R.id.item_title6);

            addToCartButton = itemView.findViewById(R.id.button4);
        }
    }
}