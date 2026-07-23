package com.example.imhsalesservices;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class search_bar extends AppCompatActivity {

    private ListView listView;
    private SearchView searchView;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.serach_bar);

        // Initialize the SearchView and ListView
        searchView = findViewById(R.id.searchView);
        listView = findViewById(R.id.listView);

        // Sample data for the list
        ArrayList<String> items = new ArrayList<>();
        items.add("Compressor1");
        items.add("Compressor2");
        items.add("Compressor3");
        items.add("Compressor4");
        items.add("Compressor5");
        items.add("Compressor6");
        items.add("Compressor7");

        // Set up the ArrayAdapter to display the items
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);

        // Adding listener to SearchView for query text changes
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false; // No action on submit
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Filter the list based on the query text
                adapter.getFilter().filter(newText);
                return false;
            }
        });
    }
}
