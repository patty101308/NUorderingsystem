package com.example.nuorderingsystem;
activity

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    TextView txtFood, txtPrice, txtCustomer;
    Button btnShareOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtFood = findViewById(R.id.txtFood);
        txtPrice = findViewById(R.id.txtPrice);
        txtCustomer = findViewById(R.id.txtCustomer);
        btnShareOrder = findViewById(R.id.btnShareOrder);

        Intent intent = getIntent();

        String food = intent.getStringExtra("food");
        String price = intent.getStringExtra("price");
        String username = intent.getStringExtra("username");

        txtFood.setText("Food: " + food);
        txtPrice.setText("Price: " + price);
        txtCustomer.setText("Customer: " + username);

        btnShareOrder.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(
                    Intent.EXTRA_TEXT,
                    "NU ORDERING SYSTEM\n" +
                            "Food: " + food + "\n" +
                            "Price: " + price + "\n" +
                            "Customer: " + username
            );

            startActivity(
                    Intent.createChooser(
                            share,
                            "Share Order"
                    )
            );
        });
    }
}