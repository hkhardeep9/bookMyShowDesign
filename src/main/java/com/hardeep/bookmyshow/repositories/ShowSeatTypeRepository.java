package com.hardeep.bookmyshow.repositories;

import com.hardeep.bookmyshow.models.Show;
import com.hardeep.bookmyshow.models.ShowSeatType;
import org.springframework.boot.json.JacksonJsonParser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ShowSeatTypeRepository extends JpaRepository<ShowSeatType, Long> {
    List<ShowSeatType> findAllByShowEquals(Show show);
}
