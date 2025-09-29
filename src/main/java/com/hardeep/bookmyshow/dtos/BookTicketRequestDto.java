package com.hardeep.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class BookTicketRequestDto {
    private long showId;
    private List<Long> showSeatId;
}
