package com.hardeep.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{
    //Seat:SeatType
    //1:1
    //M:1
    @ManyToOne
    private SeatType seatType;
    private String name;
    private int row;
    private int col;
}
