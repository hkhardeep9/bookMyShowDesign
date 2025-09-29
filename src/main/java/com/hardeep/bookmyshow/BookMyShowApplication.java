package com.hardeep.bookmyshow;

import com.hardeep.bookmyshow.controllers.TicketController;
import com.hardeep.bookmyshow.dtos.BookTicketResponseDto;
import com.hardeep.bookmyshow.models.Actor;
import com.hardeep.bookmyshow.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookMyShowApplication implements CommandLineRunner {
    private TicketController ticketController;

    @Autowired
    public BookMyShowApplication(TicketController ticketController) {
        this.ticketController = ticketController;
    }
    public static void main(String[] args) {

        SpringApplication.run(BookMyShowApplication.class, args);


    }

    @Override
    public void run(String... args) throws Exception {
        //H/W
        //0. Have controllers to create a movie
        //1. Create a city
        //2. Create a theater
        //3. Create 3 seat types:vip, gold, platinum
        //4. create 50 seats in above theater
        //5. Create a show -
        //      showController.createShow(Long MovieId, date StartTime, Date EndTime);
        //BookTicketResponseDto responseDto = ticketController.bookTicket(showId and showSeatId);
    }
}
