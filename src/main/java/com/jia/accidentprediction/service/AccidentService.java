package com.jia.accidentprediction.service;

import com.jia.accidentprediction.model.AccidentData;
import com.jia.accidentprediction.repository.AccidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class AccidentService {

    @Autowired
    private AccidentRepository accidentRepository;

    public AccidentData saveAccident(AccidentData data) {
        return accidentRepository.save(data);
    }

    public List<AccidentData> getAll() {
        return accidentRepository.findAll();
    }

    public Optional<AccidentData> getAccidentById(Long id) {
        return accidentRepository.findById(id);
    }

    public List<AccidentData> getRecentAccidents(int limit) {
        return accidentRepository.findTopNByOrderByTimestampDesc(limit);
    }

    public List<AccidentData> getBySeverity(boolean severe) {
        return accidentRepository.findBySevere(severe);
    }

    public List<AccidentData> getByDateRange(LocalDateTime from, LocalDateTime to) {
        return accidentRepository.findByTimestampBetween(from, to);
    }

    public void deleteAll() {
        accidentRepository.deleteAll();
    }
}
