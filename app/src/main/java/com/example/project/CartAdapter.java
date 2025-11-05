package com.example.project;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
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

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.List;
import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder>{

    private final Context context;
    private ArrayList<CartItem> cartList;

    public CartAdapter(Context context, List<CartItem> cartList) {
        this.context = context;
        this.cartList = (ArrayList<CartItem>) cartList;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.cart_layout, parent, false);
        return new CartViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {

        SharedPreferences sharedPreferences = context.getSharedPreferences("Name",MODE_PRIVATE);
        String userID = sharedPreferences.getString("ID","");

        CartItem cartItem = cartList.get(position);
        String qty = String.valueOf(cartItem.getItem_qty());

        if(userID.equals(cartItem.getUser_id())){
            DatabaseReference itemRef = FirebaseDatabase.getInstance().getReference("itemobj");

            itemRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    for(DataSnapshot snapshot1 : snapshot.getChildren()){
                        if(snapshot1.child("key").getValue().toString().equals(cartItem.getItem_id())){
                            holder.itemName.setText(snapshot1.child("item_name").getValue().toString());

                            holder.itemPrice.setText(snapshot1.child("price").getValue().toString());

                            holder.itemQuantity.setText(qty);
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
        }

        holder.remove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cartItemKey = cartItem.getKey();

                Toast.makeText(context, "Cart Item ID: " + cartItemKey, Toast.LENGTH_SHORT).show();

                DatabaseReference database = FirebaseDatabase.getInstance().getReference("cartobj");
                database.child(cartItemKey).removeValue().addOnCompleteListener(completionTask -> {
                    if (completionTask.isSuccessful()) {
                        Toast.makeText(v.getContext(), "Item removed successfully.", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(v.getContext(), "Failed to remove item.", Toast.LENGTH_SHORT).show();
                        Log.e("CartAdapter", "Deletion failed: ", completionTask.getException());
                    }
                });
            }
        });

    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public void setItems(List<CartItem> newList) {
        this.cartList = (ArrayList<CartItem>) newList;
        notifyDataSetChanged();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {

        TextView itemName;
        TextView itemPrice;
        TextView itemQuantity;
        Button remove;

        public CartViewHolder(@NonNull View cartView) {
            super(cartView);

            itemName = itemView.findViewById(R.id.item_title);

            itemPrice = itemView.findViewById(R.id.item_title5);

            itemQuantity = itemView.findViewById(R.id.item_title6);

            remove = itemView.findViewById(R.id.button4);
        }
    }
}