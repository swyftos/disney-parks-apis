package com.assaabloy.seos.access.util;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class InvalidCounterException extends SeosException {
    private final short expectedCounter;

    public InvalidCounterException(short s) {
        super("Random ICC validation failed");
        this.expectedCounter = s;
    }

    public int expectedCounter() {
        return this.expectedCounter;
    }
}
