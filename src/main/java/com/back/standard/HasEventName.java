package com.back.standard;

public interface HasEventName {

    default String getEventName() {
        return this.getClass().getSimpleName();
    }
}
