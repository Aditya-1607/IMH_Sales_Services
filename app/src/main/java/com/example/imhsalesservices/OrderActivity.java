package com.example.imhsalesservices;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import android.content.Intent;

public class OrderActivity extends AppCompatActivity {

    private RecyclerView ordersRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.orders); // Reference to order.xml layout file

        // Set up the Toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Show back button

        // Set up the RecyclerView
        ordersRecyclerView = findViewById(R.id.orders_list);
        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Add order options to the RecyclerView
        OrdersAdapter adapter = new OrdersAdapter(getOrderOptions());
        ordersRecyclerView.setAdapter(adapter);
    }

    // This method returns a list of order options
    private String[] getOrderOptions() {
        return new String[] {
                "Order #1: Laptop",
                "Order #2: Smartphone",
                "Order #3: Wireless Headphones",
                "Order #4: Tablet",
                "Order #5: Smartwatch"
        };
    }

    // Handle back button press
    @Override
    public boolean onSupportNavigateUp() {
        // This will handle the back button press
        onBackPressed();
        return true;
    }

    // Sample adapter for RecyclerView
    private class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.OrdersViewHolder> {

        private String[] orderOptions;

        public OrdersAdapter(String[] orderOptions) {
            this.orderOptions = orderOptions;
        }

        @Override
        public OrdersViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(OrderActivity.this).inflate(android.R.layout.simple_list_item_1, parent, false);
            return new OrdersViewHolder(view);
        }

        @Override
        public void onBindViewHolder(OrdersViewHolder holder, int position) {
            String orderOption = orderOptions[position];
            holder.orderText.setText(orderOption);
            holder.itemView.setOnClickListener(v -> {
                // Handle click action, like navigating to the order details screen
                // For now, we'll just display a Toast
                Toast.makeText(OrderActivity.this, orderOption + " clicked", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return orderOptions.length;
        }

        // ViewHolder class to hold each item view in the RecyclerView
        public class OrdersViewHolder extends RecyclerView.ViewHolder {
            TextView orderText;

            public OrdersViewHolder(View itemView) {
                super(itemView);
                orderText = itemView.findViewById(android.R.id.text1);
            }
        }
    }
}
