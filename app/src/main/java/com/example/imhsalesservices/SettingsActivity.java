package com.example.imhsalesservices;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    private RecyclerView settingsRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings); // Reference to settings.xml layout file

        // Set up the Toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Show back button

        // Set up the RecyclerView
        settingsRecyclerView = findViewById(R.id.settings_list);
        settingsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Add settings options to the RecyclerView
        SettingsAdapter adapter = new SettingsAdapter(getSettingsOptions());
        settingsRecyclerView.setAdapter(adapter);
    }

    // This method returns a list of settings options
    private String[] getSettingsOptions() {
        return new String[] {
                "Change Password",
                "Notifications",
                "Privacy Settings",
                "Language",
                "About Us"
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
    private class SettingsAdapter extends RecyclerView.Adapter<SettingsAdapter.SettingsViewHolder> {

        private String[] settingsOptions;

        public SettingsAdapter(String[] settingsOptions) {
            this.settingsOptions = settingsOptions;
        }

        @Override
        public SettingsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(SettingsActivity.this).inflate(android.R.layout.simple_list_item_1, parent, false);
            return new SettingsViewHolder(view);
        }

        @Override
        public void onBindViewHolder(SettingsViewHolder holder, int position) {
            String settingOption = settingsOptions[position];
            holder.settingText.setText(settingOption);
            holder.itemView.setOnClickListener(v -> {
                // Handle click action, like navigating to the setting's detailed screen
                // For now, we'll just display a Toast
                Toast.makeText(SettingsActivity.this, settingOption + " clicked", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return settingsOptions.length;
        }

        // ViewHolder class to hold each item view in the RecyclerView
        public class SettingsViewHolder extends RecyclerView.ViewHolder {
            TextView settingText;

            public SettingsViewHolder(View itemView) {
                super(itemView);
                settingText = itemView.findViewById(android.R.id.text1);
            }
        }
    }
}
