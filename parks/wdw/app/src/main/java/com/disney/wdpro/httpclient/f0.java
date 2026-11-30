package com.disney.wdpro.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface f0 {
    void intercept(e0<?> e0Var) throws u;

    default void interceptException(IOException iOException) {
    }

    boolean interceptResponse(int i);

    default void responseBodyEnd() {
    }

    default void responseBodyStart() {
    }

    boolean shouldRetryRequest();
}
