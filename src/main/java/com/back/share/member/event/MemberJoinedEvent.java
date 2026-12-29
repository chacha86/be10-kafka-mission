package com.back.share.member.event;

import com.back.share.member.dto.MemberDto;
import com.back.standard.HasEventName;

public record MemberJoinedEvent(
    MemberDto memberDto
) implements HasEventName {
}
