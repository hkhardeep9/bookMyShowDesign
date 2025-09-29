package com.hardeep.bookmyshow.services;

import com.hardeep.bookmyshow.models.Show;
import com.hardeep.bookmyshow.models.ShowSeat;
import com.hardeep.bookmyshow.models.ShowSeatType;
import com.hardeep.bookmyshow.repositories.ShowSeatTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TicketPriceCalculator {
    private ShowSeatTypeRepository showSeatTypeRepository;
    @Autowired
    public TicketPriceCalculator(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }
    public double calculateTicketPrice(List<ShowSeat> showSeats) {
        Show show = showSeats.get(0).getShow();
        // 1. get Show seat type objects for this show
        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShowEquals(show);
        //2. Add the prices and done
        double amount = 0;
        for(ShowSeat showSeat : showSeats){
            for(ShowSeatType showSeatType : showSeatTypes){
                if(showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())){
                    amount+= showSeatType.getPrice();
                }
            }
        }
        return amount;
    }
}
