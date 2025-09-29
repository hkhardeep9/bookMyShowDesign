package com.hardeep.bookmyshow.controllers;

import com.hardeep.bookmyshow.dtos.BookTicketRequestDto;
import com.hardeep.bookmyshow.dtos.BookTicketResponseDto;
import com.hardeep.bookmyshow.exceptions.SeatNotAvailableException;
import com.hardeep.bookmyshow.models.Ticket;
import com.hardeep.bookmyshow.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class TicketController {
    private TicketService ticketService;
    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    public BookTicketResponseDto bookTicket(BookTicketRequestDto requestDto) {
        Long showId = requestDto.getShowId();
        List<Long> showSeatIds = requestDto.getShowSeatId();
        try{
            Ticket ticket = ticketService.bookTicket(
                    showId,showSeatIds
            );
            BookTicketResponseDto resp = new BookTicketResponseDto();
            resp.setStatus("Success");
            resp.setTicket(ticket);
            return resp;
        }catch(SeatNotAvailableException e){
            BookTicketResponseDto resp = new BookTicketResponseDto();
            resp.setStatus("Fail");
        }
        return null;
    }
}
