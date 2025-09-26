package com.hardeep.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    //Movie:Actor
    //1:M
    //M:1
    @ManyToMany
    private List<Actor> actors;
    private String name;

}
