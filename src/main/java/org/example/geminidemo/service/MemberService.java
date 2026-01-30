package org.example.geminidemo.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.example.geminidemo.domain.Member;
import org.example.geminidemo.dto.MemberResponseDto;
import org.example.geminidemo.repository.MemberRepository;
import org.example.geminidemo.repository.spec.MemberSpecification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public MemberResponseDto findById(Long id) {
        return memberRepository.findById(id)
            .map(MemberResponseDto::from)
            .orElseThrow(() -> new EntityNotFoundException("Member not found with id: " + id));
    }

    public MemberResponseDto findByIdWithSpec(Long id) {
        return memberRepository.findOne(MemberSpecification.hasId(id))
            .map(MemberResponseDto::from)
            .orElseThrow(() -> new EntityNotFoundException("Member not found with id: " + id));
    }
}
