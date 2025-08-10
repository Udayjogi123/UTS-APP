package com.ws.example.uts;

import java.io.Serializable;

public class Ticket implements Serializable {
    String from, to, date;
    int passengers;

    public Ticket(String from, String to, int passengers, String date) {
        this.from = from;
        this.to = to;
        this.passengers = passengers;
        this.date = date;
    }
}
