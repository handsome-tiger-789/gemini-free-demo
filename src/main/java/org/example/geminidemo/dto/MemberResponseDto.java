package org.example.geminidemo.dto;

import org.example.geminidemo.domain.Member;

public record MemberResponseDto(Long id, String name) {
    public static MemberResponseDto from(Member member) {
        return new MemberResponseDto(member.getId(), member.getName());
    }
}
