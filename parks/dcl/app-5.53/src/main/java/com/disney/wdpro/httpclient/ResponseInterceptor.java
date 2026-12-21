package com.disney.wdpro.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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
