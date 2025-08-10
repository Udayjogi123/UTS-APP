package com.ws.example.uts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    Button bookTicketBtn, viewTicketsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        bookTicketBtn = findViewById(R.id.bookTicketBtn);
        viewTicketsBtn = findViewById(R.id.viewTicketsBtn);

        bookTicketBtn.setOnClickListener(v -> startActivity(new Intent(this, BookTicketActivity.class)));
        viewTicketsBtn.setOnClickListener(v -> startActivity(new Intent(this, TicketDetailsActivity.class)));
    }
}
