package com.ramadan.golf.repository;

import com.ramadan.golf.model.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    List<Tournament> findByLocationContaining(String location);
    List<Tournament> findByStartDate(LocalDate startDate);
}