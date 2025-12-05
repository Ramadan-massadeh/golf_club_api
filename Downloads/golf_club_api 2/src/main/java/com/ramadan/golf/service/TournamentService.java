package com.ramadan.golf.service;

import com.ramadan.golf.model.Member;
import com.ramadan.golf.model.Tournament;
import com.ramadan.golf.repository.TournamentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TournamentService {

    private final TournamentRepository tournamentRepository;

    public TournamentService(TournamentRepository tournamentRepository) {
        this.tournamentRepository = tournamentRepository;
    }

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public Tournament getTournamentById(Long id) {
        return tournamentRepository.findById(id).orElse(null);
    }

    public Tournament addTournament(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    public Tournament updateTournament(Long id, Tournament updated) {
        Tournament existing = tournamentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setLocation(updated.getLocation());
        existing.setEntryFee(updated.getEntryFee());
        existing.setCashPrize(updated.getCashPrize());

        return tournamentRepository.save(existing);
    }

    public void deleteTournament(Long id) {
        tournamentRepository.deleteById(id);
    }

    public List<Tournament> searchByLocation(String location) {
        return tournamentRepository.findByLocationContaining(location);
    }

    public List<Tournament> searchByStartDate(LocalDate date) {
        return tournamentRepository.findByStartDate(date);
    }

    public List<Member> getMembersInTournament(Long tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId).orElse(null);
        if (tournament == null) return List.of();
        return tournament.getMembers();
    }
}