package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    CheckBox checkChicken, checkBurger, checkSpaghetti,
            checkCokeFloat, checkPeachMangoPie;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);

        checkChicken = findViewById(R.id.checkChicken);
        checkBurger = findViewById(R.id.checkBurgerSteak);
        checkSpaghetti = findViewById(R.id.checkSpaghetti);
        checkCokeFloat = findViewById(R.id.checkCokeFloat);
        checkPeachMangoPie = findViewById(R.id.checkPeachMangoPie);

        btnShare = findViewById(R.id.btnShare);

        String receivedUsername = getIntent()
                .getStringExtra("username");

        final String username =
                (receivedUsername == null || receivedUsername.isEmpty())
                        ? "Guest" : receivedUsername;

        txtWelcome.setText("Welcome, " + username + "!");

        btnShare.setOnClickListener(v -> {

            StringBuilder selectedFoods = new StringBuilder();
            int totalPrice = 0;

            if (checkChicken.isChecked()) {
                selectedFoods.append("1pc Chicken With Rice\n");
                totalPrice += 102;
            }

            if (checkBurger.isChecked()) {
                selectedFoods.append("1pc Burger Steak\n");
                totalPrice += 79;
            }

            if (checkSpaghetti.isChecked()) {
                selectedFoods.append("1pc Spaghetti\n");
                totalPrice += 79;
            }

            if (checkCokeFloat.isChecked()) {
                selectedFoods.append("1pc Coke Float\n");
                totalPrice += 45;
            }

            if (checkPeachMangoPie.isChecked()) {
                selectedFoods.append("1pc Peach Mango Pie\n");
                totalPrice += 40;
            }

            if (selectedFoods.length() == 0) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please select at least one food.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class
            );

            intent.putExtra("food", selectedFoods.toString());
            intent.putExtra("price", totalPrice);
            intent.putExtra("username", username);

            startActivity(intent);
        });
    }
}
