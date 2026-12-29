package com.back.boundedContext.member.in;

import com.back.global.eventPublisher.EventPublisher;
import com.back.share.member.dto.MemberDto;
import com.back.share.member.event.MemberJoinedEvent;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class MemberDataInit {
    private final MemberDataInit self;
    private final EventPublisher eventPublisher;

    public MemberDataInit(
            @Lazy MemberDataInit self,
            EventPublisher eventPublisher
    ) {
        this.self = self;
        this.eventPublisher = eventPublisher;
    }

    @Bean
    public ApplicationRunner baseInitMemberDataRunner() {
        return args -> {
            self.publishMemberJoinedEvent();
        };
    }

    @Transactional
    public void publishMemberJoinedEvent() {
        eventPublisher.publish(
                new MemberJoinedEvent(
                        new MemberDto(1)
                )
        );
    }


}
