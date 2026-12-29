package com.back.infra.kafka;

import com.back.standard.HasEventName;

public record TestEvent(
        String msg
) implements HasEventName {
}
