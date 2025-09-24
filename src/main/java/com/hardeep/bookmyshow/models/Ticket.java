package com.hardeep.bookmyshow.models;

import java.util.Date;
import java.util.List;

public class Ticket extends BaseModel{
    private Show show;
    private List<Payment> payments;
    private double amount;
    private List<ShowSeat> showSeats;
    private Date BookingTime;
    private TicketStatus ticketStatus;


}
