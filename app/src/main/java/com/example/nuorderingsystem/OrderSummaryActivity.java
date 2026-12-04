package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class OrderSummaryActivity extends AppCompatActivity {

    TextView txtFood, txtPrice, txtCustomer;
    Button btnShareOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary2);

        txtFood = findViewById(R.id.txtFood);
        txtPrice = findViewById(R.id.txtPrice);
        txtCustomer = findViewById(R.id.txtCustomer);

        btnShareOrder = findViewById(R.id.btnShareOrder);

        Intent intent = getIntent();

        String food = intent.getStringExtra("food");
        int price = intent.getIntExtra("price", 0);
        String username = intent.getStringExtra("username");

        if (food == null) {
            food = "";
        }

        if (username == null) {
            username = "Guest";
        }

        txtFood.setText("Foods:\n" + food);

        txtPrice.setText(
                String.format(Locale.getDefault(),
                        "Price: ₱%.2f", (double) price)
        );

        txtCustomer.setText("Customer: " + username);

        btnShareOrder.setOnClickListener(v -> {

            String orderDetails =
                    "NU ORDERING SYSTEM\n\n" +
                            txtFood.getText().toString() + "\n" +
                            txtPrice.getText().toString() + "\n" +
                            txtCustomer.getText().toString();

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, orderDetails);

            startActivity(
                    Intent.createChooser(share, "Share Order")
            );
        });
    }
}
