package com.hardeep.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Theater extends BaseModel{
    private String name;
    private String address;
    //Theater:Auditorium
    //1:m
    //1:1
    @OneToMany
    private List<Auditorium> auditorium;
    private String company;

}
