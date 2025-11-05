package com.example.cst2335_project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Main activity that serves as the landing page for the group project.
 * Provides navigation buttons to each team member's module.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCarsForSale = findViewById(R.id.btnCarsForSale);
        Button btnMember2 = findViewById(R.id.btnMember2);
        Button btnMember3 = findViewById(R.id.btnMember3);
        Button btnMember4 = findViewById(R.id.btnMember4);

        // Cars For Sale Module (Your part)
        btnCarsForSale.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CarListActivity.class);
            startActivity(intent);
        });

        // TODO: Other team members will add their activities here
        btnMember2.setOnClickListener(v -> {
            // Intent to Member2Activity
        });

        btnMember3.setOnClickListener(v -> {
            // Intent to Member3Activity
        });

        btnMember4.setOnClickListener(v -> {
            // Intent to Member4Activity
        });
    }
}