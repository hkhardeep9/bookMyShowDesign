package com.hardeep.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
@Getter
@Setter
@Entity
public class Ticket extends BaseModel{
    //Ticket:Show
    //1:1
    //M:1
    @ManyToOne
    private Show show;
    //Ticket:Payment
    //1:m
    //1:1
    @OneToMany
    private List<Payment> payments;
    private double amount;

    //Ticket:ShowSeat
    //1:m
    //m:1 - when cancellation happens, 1 show seat can be booked by many tickets
    @ManyToMany
    private List<ShowSeat> showSeats;
    private Date BookingTime;
    @Enumerated(EnumType.ORDINAL)
    private TicketStatus ticketStatus;


}
