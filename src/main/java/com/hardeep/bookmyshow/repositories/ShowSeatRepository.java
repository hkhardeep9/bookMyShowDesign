package com.hardeep.bookmyshow.repositories;

import com.hardeep.bookmyshow.models.ShowSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<ShowSeat> findAllByIdIn(List<Long> showSeatIds);


    //Another usage
    //Select * from show_seat where id = {} and show_id = {}
    //List<ShowSeat> findAllByShowEquals(Show show)

    //If the show seat passed in parameter doesn't have an id:
    // create a new row
    // else it updates show seat with that id
    ShowSeat save(ShowSeat showSeat);
}
