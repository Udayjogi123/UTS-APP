package com.ws.example.uts;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TicketDetailsActivity extends AppCompatActivity {
    TextView details;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_details);

        details = findViewById(R.id.details);

        Ticket ticket = (Ticket) getIntent().getSerializableExtra("ticket");
        if (ticket != null) {
            details.setText("From: " + ticket.from + "\n"
                    + "To: " + ticket.to + "\n"
                    + "Passengers: " + ticket.passengers + "\n"
                    + "Date: " + ticket.date);
        } else {
            details.setText("No ticket found.");
        }
    }
}
