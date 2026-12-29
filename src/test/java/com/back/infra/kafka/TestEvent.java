package com.back.infra.kafka;

public record TestEvent(
        String msg
) {
    public String getEventName() {
        return this.getClass().getSimpleName();
    }
}
