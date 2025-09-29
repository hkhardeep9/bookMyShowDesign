package com.hardeep.bookmyshow.services;

import com.hardeep.bookmyshow.exceptions.SeatNotAvailableException;
import com.hardeep.bookmyshow.models.*;
import com.hardeep.bookmyshow.repositories.ShowRepository;
import com.hardeep.bookmyshow.repositories.ShowSeatRepository;
import com.hardeep.bookmyshow.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
@Service
public class TicketService {
    private ShowRepository showRepository;
    private ShowSeatRepository showSeatRepository;
    private TicketPriceCalculator ticketPriceCalculator;
    private TicketRepository ticketRepository;
    @Autowired
    public TicketService(ShowRepository showRepository, ShowSeatRepository showSeatRepository,
                         TicketPriceCalculator ticketPriceCalculator, TicketRepository ticketRepository) {
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.ticketPriceCalculator = ticketPriceCalculator;
        this.ticketRepository = ticketRepository;
    }


    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Ticket bookTicket(Long showId, List<Long> showSeatId) throws SeatNotAvailableException {
        //Step 1 : Get show with that Id
        Show show = showRepository.findByIdEquals(showId);

        //Step 2: Get Show Seat with that Id
        List<ShowSeat> showSeats = showSeatRepository.findAllByIdIn(showSeatId);

        //3: check if all of the seats are available
        for(ShowSeat showSeat : showSeats){
            if(!showSeat.getShowSeatStatus().equals(ShowSeatStatus.AVAILABLE)){
                throw new SeatNotAvailableException("Show seat " + showSeat.getId() + "not available for booking");
            }
        }

        //4.1 If available:
        //        set status to locked
        //        create a ticket and save to db
        for(ShowSeat showSeat : showSeats){
            showSeat.setShowSeatStatus(ShowSeatStatus.LOCKED);
            showSeatRepository.save(showSeat);
        }

        Ticket ticket = new Ticket();
        ticket.setTicketStatus(TicketStatus.IN_PROGRESS);
        ticket.setBookingTime(new Date());
        ticket.setShow(show);
        ticket.setShowSeats(showSeats);
        ticket.setAmount(ticketPriceCalculator.calculateTicketPrice(showSeats));

        Ticket savedTicket = ticketRepository.save(ticket);
        //4.2 If any not available
        //     throw an exception


        return savedTicket;

    }
}
