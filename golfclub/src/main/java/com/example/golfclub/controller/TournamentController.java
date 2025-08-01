package com.example.golfclub.controller;

import com.example.golfclub.model.Member;
import com.example.golfclub.model.Tournament;
import com.example.golfclub.repository.MemberRepository;
import com.example.golfclub.repository.TournamentRepository;
import com.example.golfclub.service.TournamentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/tournaments")
public class TournamentController {

    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private TournamentService tournamentService;

    @GetMapping
    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    @PostMapping
    public Tournament createTournament(@RequestBody Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    @PostMapping("/{tournamentId}/add-member/{memberId}")
    public ResponseEntity<String> addMemberToTournament(@PathVariable Long tournamentId, @PathVariable Long memberId) {
        tournamentService.addMemberToTournament(tournamentId, memberId);
        return ResponseEntity.ok("Member added to tournament successfully");
    }

    @GetMapping("/{tournamentId}/members")
    public Set<Member> getTournamentMembers(@PathVariable Long tournamentId) {
        return tournamentService.getMembers(tournamentId);
    }
}
