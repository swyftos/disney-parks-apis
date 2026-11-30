package com.assaabloy.seos.access;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AuthenticationCounterException extends SessionException {
    private final int counter;

    AuthenticationCounterException(int i) {
        super(SessionException.Phase.AUTHENTICATION, "Random ICC validation failed");
        this.counter = i;
    }

    public int cardExpectedCounter() {
        return this.counter;
    }
}
