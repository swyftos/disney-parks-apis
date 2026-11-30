package com.disney.wdpro.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ResponseInterceptor {
    void intercept(Response<?> response) throws InterceptException;

    default void interceptException(IOException iOException) {
    }

    boolean interceptResponse(int i);

    default void responseBodyEnd() {
    }

    default void responseBodyStart() {
    }

    boolean shouldRetryRequest();
}
