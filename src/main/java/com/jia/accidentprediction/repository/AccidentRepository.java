package com.jia.accidentprediction.repository;


import com.jia.accidentprediction.model.AccidentData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AccidentRepository extends JpaRepository<AccidentData, Long> {
    @Query(value = "SELECT * FROM accident_data ORDER BY timestamp DESC LIMIT :limit", nativeQuery = true)
    List<AccidentData> findTopNByOrderByTimestampDesc(@Param("limit") int limit);

    List<AccidentData> findBySevere(boolean severe);

    @Query("SELECT a FROM AccidentData a WHERE a.timestamp BETWEEN :start AND :end")
    List<AccidentData> findByTimestampBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

}



