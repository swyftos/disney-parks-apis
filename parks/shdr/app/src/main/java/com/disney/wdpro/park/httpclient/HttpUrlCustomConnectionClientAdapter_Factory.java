package com.disney.wdpro.park.httpclient;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HttpUrlCustomConnectionClientAdapter_Factory implements Factory {
    private static final HttpUrlCustomConnectionClientAdapter_Factory INSTANCE = new HttpUrlCustomConnectionClientAdapter_Factory();

    public static HttpUrlCustomConnectionClientAdapter_Factory create() {
        return INSTANCE;
    }

    public static HttpUrlCustomConnectionClientAdapter newHttpUrlCustomConnectionClientAdapter() {
        return new HttpUrlCustomConnectionClientAdapter();
    }

    public static HttpUrlCustomConnectionClientAdapter provideInstance() {
        return new HttpUrlCustomConnectionClientAdapter();
    }

    @Override // javax.inject.Provider
    public HttpUrlCustomConnectionClientAdapter get() {
        return provideInstance();
    }
}
