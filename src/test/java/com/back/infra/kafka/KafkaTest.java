package com.back.infra.kafka;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.ActiveProfiles;

import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@EmbeddedKafka(topics = "MyEvent")
@SpringBootTest
class KafkaTest {
    @Autowired
    private MyEventListener listener;
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Test
    @DisplayName("MyEvent 토픽에 발행한 메시지를 리스너가 수신한다")
    void send_deliversMyEventToListener() throws Exception {
        // given
        MyEvent myEvent = new MyEvent("hello kafka");

        // when
        kafkaTemplate.send(myEvent.getEventName(), myEvent).get(10, TimeUnit.SECONDS);

        boolean received = listener.getLatch().await(10, TimeUnit.SECONDS);

        // then
        assertThat(received).isTrue();
        assertThat(listener.getReceivedEvent().msg()).isEqualTo("hello kafka");
    }
}
