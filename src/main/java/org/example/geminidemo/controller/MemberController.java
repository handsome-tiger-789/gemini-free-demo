package org.example.geminidemo.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.example.geminidemo.domain.Member;
import org.example.geminidemo.dto.MemberResponseDto;
import org.example.geminidemo.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/members")
    public ResponseEntity<List<Member>> findAll() {
        return ResponseEntity.ok(memberService.findAll());
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<MemberResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.findById(id));
    }

    @GetMapping("/members/{id}/spec")
    public ResponseEntity<MemberResponseDto> findByIdWithSpec(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.findByIdWithSpec(id));
    }
}
