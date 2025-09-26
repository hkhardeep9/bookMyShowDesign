package com.hardeep.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class City extends BaseModel{
    private String name;
    //C:T
    //1:M
    //1:1
    @OneToMany
    private List<Theater> theaters;
}
