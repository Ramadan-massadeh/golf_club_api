package com.ramadan.golf.service;

import com.ramadan.golf.model.Member;
import com.ramadan.golf.model.Tournament;
import com.ramadan.golf.repository.MemberRepository;
import com.ramadan.golf.repository.TournamentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final TournamentRepository tournamentRepository;

    public MemberService(MemberRepository memberRepository, TournamentRepository tournamentRepository) {
        this.memberRepository = memberRepository;
        this.tournamentRepository = tournamentRepository;
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    public Member addMember(Member member) {
        return memberRepository.save(member);
    }

    public Member updateMember(Long id, Member updated) {
        Member existing = memberRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setMembershipStartDate(updated.getMembershipStartDate());
        existing.setMembershipDuration(updated.getMembershipDuration());

        return memberRepository.save(existing);
    }

    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }

    public List<Member> searchByName(String name) {
        return memberRepository.findByNameContaining(name);
    }

    public List<Member> searchByPhone(String phone) {
        return memberRepository.findByPhoneContaining(phone);
    }

    public List<Member> searchByStartDate(LocalDate date) {
        return memberRepository.findAll().stream()
                .filter(m -> m.getMembershipStartDate() != null && m.getMembershipStartDate().equals(date))
                .toList();
    }

    public boolean addMemberToTournament(Long memberId, Long tournamentId) {
        Member member = memberRepository.findById(memberId).orElse(null);
        Tournament tournament = tournamentRepository.findById(tournamentId).orElse(null);

        if (member == null || tournament == null) {
            return false;
        }

        tournament.getMembers().add(member);
        tournamentRepository.save(tournament);

        return true;
    }
}