package com.ws.example.uts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class BookTicketActivity extends AppCompatActivity {
    EditText fromStation, toStation, passengers, travelDate;
    Button confirmBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_ticket);

        fromStation = findViewById(R.id.fromStation);
        toStation = findViewById(R.id.toStation);
        passengers = findViewById(R.id.passengers);
        travelDate = findViewById(R.id.travelDate);
        confirmBtn = findViewById(R.id.confirmBtn);

        confirmBtn.setOnClickListener(v -> {
            String from = fromStation.getText().toString();
            String to = toStation.getText().toString();
            int count = Integer.parseInt(passengers.getText().toString());
            String date = travelDate.getText().toString();

            Ticket ticket = new Ticket(from, to, count, date);

            Intent i = new Intent(this, TicketDetailsActivity.class);
            i.putExtra("ticket", ticket);
            startActivity(i);
            finish();
        });
    }
}
