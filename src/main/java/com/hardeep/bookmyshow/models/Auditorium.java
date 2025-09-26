package com.hardeep.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Auditorium extends BaseModel{
    private String name;
    //Auditorim:Show
    //1:m
    //1:1
    @OneToMany(mappedBy = "auditorium")
    private List<Show> shows;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private List<Feature> features;
    //A:S
    //1:m
    @OneToMany
    private List<Seat> seats;


}
