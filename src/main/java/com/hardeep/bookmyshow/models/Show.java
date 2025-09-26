package com.hardeep.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
@Getter
@Setter
@Entity
public class Show extends BaseModel{
    //Show:Auditorium
    //1:1
    //M:1
    @ManyToOne
    private Auditorium auditorium;
    private Date startTime;
    private Date endTime;
    //Show:Movie
    //1:1
    //M:1
    @ManyToOne
    private Movie movie;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    List<Feature> features;
    //Show:Seat
    //1:M
    //M:1
    @ManyToMany
    private List<Seat> seats;
}
