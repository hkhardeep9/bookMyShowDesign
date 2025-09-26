package com.hardeep.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeatType extends BaseModel{
    //SST:S
    //1:1
    //M:1
    @ManyToOne
    private Show show;
    //SST:ST
    //1:1
    //M:1
    @ManyToOne
    private SeatType seatType;
    private double price;
}
