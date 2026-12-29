package com.back.global.eventPublisher;

import com.back.standard.HasEventName;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventPublisher {

    private final KafkaTemplate<String, HasEventName> kafkaTemplate;

    public void publish(HasEventName event) {
        kafkaTemplate.send(event.getEventName(), event);
    }
}
