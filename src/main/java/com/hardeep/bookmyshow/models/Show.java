package com.hardeep.bookmyshow.models;

import java.util.Date;
import java.util.List;

public class Show extends BaseModel{
    private Auditorium auditorium;
    private Date startTime;
    private Date endTime;
    private Movie movie;
    List<Feature> features;
    private List<Seat> seats;
}
