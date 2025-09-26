package com.hardeep.bookmyshow;

import com.hardeep.bookmyshow.models.Actor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookMyShowApplication {

    public static void main(String[] args) {

        SpringApplication.run(BookMyShowApplication.class, args);
        Actor actor = new Actor();
        actor.getName();
        actor.setName("SRK");

    }

}
