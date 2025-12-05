package com.ramadan.golf.controller;

import com.ramadan.golf.model.Member;
import com.ramadan.golf.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }

    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberService.addMember(member);
    }

    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id, @RequestBody Member member) {
        return memberService.updateMember(id, member);
    }

    @DeleteMapping("/{id}")
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }

    @GetMapping("/search/name")
    public List<Member> searchByName(@RequestParam String name) {
        return memberService.searchByName(name);
    }

    @GetMapping("/search/phone")
    public List<Member> searchByPhone(@RequestParam String phone) {
        return memberService.searchByPhone(phone);
    }

    @GetMapping("/search/start-date")
    public List<Member> searchByStartDate(@RequestParam String date) {
        LocalDate parsed = LocalDate.parse(date);
        return memberService.searchByStartDate(parsed);
    }

    @PostMapping("/{memberId}/tournaments/{tournamentId}")
    public boolean addMemberToTournament(@PathVariable Long memberId, @PathVariable Long tournamentId) {
        return memberService.addMemberToTournament(memberId, tournamentId);
    }
}