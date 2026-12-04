package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    RadioGroup radioGroupFood;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        radioGroupFood = findViewById(R.id.radioGroupFoodChoices);
        btnShare = findViewById(R.id.btnShare);

        String username = getIntent()
                .getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");


        btnShare.setOnClickListener(v -> {

            int selectedId =
                    radioGroupFood.getCheckedRadioButtonId();

            if (selectedId == -1) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Please select a food.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            RadioButton selectedFood =
                    findViewById(selectedId);

            String order = selectedFood.getText().toString();

            int separator = order.lastIndexOf("•");

            String food = order.substring(0, separator).trim();
            String price = order.substring(separator + 1).trim();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class
            );

            intent.putExtra("food", food);
            intent.putExtra("price", price);
            intent.putExtra("username", username);

            startActivity(intent);
        });

            );
        });
    }
}