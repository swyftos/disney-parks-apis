package com.disney.wdpro.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface g0 {
    void intercept(f0<?> f0Var) throws v;

    default void interceptException(IOException iOException) {
    }

    boolean interceptResponse(int i);

    default void responseBodyEnd() {
    }

    default void responseBodyStart() {
    }

    boolean shouldRetryRequest();
}
