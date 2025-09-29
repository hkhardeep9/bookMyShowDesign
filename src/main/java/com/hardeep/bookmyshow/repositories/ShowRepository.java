package com.hardeep.bookmyshow.repositories;

import com.hardeep.bookmyshow.models.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {
    Show findByIdEquals(Long id);
    //Select * from shows where id equals = {}
}
