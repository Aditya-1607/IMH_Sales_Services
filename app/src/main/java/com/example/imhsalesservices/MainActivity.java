package com.example.imhsalesservices;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ImageButton imageButton = findViewById(R.id.profile);
        imageButton.setImageResource(R.drawable.pngegg);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Intent intent = null;

            if (item.getItemId() == R.id.home) {
                intent = new Intent(MainActivity.this, MainActivity.class);
            } else if (item.getItemId() == R.id.search) {
                intent = new Intent(MainActivity.this, search_bar.class);
            } else if (item.getItemId() == R.id.settings) {
                intent = new Intent(MainActivity.this, SettingsActivity.class);
            }else if (item.getItemId() == R.id.order) {
                intent = new Intent(MainActivity.this, OrderActivity.class);
            }

            if (intent != null) {
                startActivity(intent);
            }

            return true;
        });
    }
}
