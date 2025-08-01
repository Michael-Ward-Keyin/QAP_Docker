package com.example.golfclub.controller;

import com.example.golfclub.model.Member;
import com.example.golfclub.model.Tournament;
import com.example.golfclub.repository.MemberRepository;
import com.example.golfclub.repository.TournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private TournamentRepository tournamentRepository;

    @PostMapping
    public Member createMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    @PostMapping("/{memberId}/tournaments/{tournamentId}")
    public Member addTournamentToMember(@PathVariable Long memberId, @PathVariable Long tournamentId) {
        Optional<Member> memberOpt = memberRepository.findById(memberId);
        Optional<Tournament> tournamentOpt = tournamentRepository.findById(tournamentId);

        if (memberOpt.isPresent() && tournamentOpt.isPresent()) {
            Member member = memberOpt.get();
            Tournament tournament = tournamentOpt.get();

            member.getTournaments().add(tournament);
            tournament.getMembers().add(member);

            tournamentRepository.save(tournament);
            return memberRepository.save(member);
        } else {
            throw new RuntimeException("Member or Tournament not found.");
        }
    }

    @GetMapping("/{memberId}/tournaments")
    public Set<Tournament> getTournamentsForMember(@PathVariable Long memberId) {
        return memberRepository.findById(memberId)
                .map(Member::getTournaments)
                .orElse(null);
    }
}
