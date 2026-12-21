package com.disney.wdpro.photopassdownloads.network;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AuthInterceptor_Factory implements Factory<AuthInterceptor> {
    private final Provider<TokenProvider> tokenProvider;

    public AuthInterceptor_Factory(Provider<TokenProvider> tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthInterceptor m9959get() {
        return newInstance((TokenProvider) this.tokenProvider.get());
    }

    public static AuthInterceptor_Factory create(Provider<TokenProvider> tokenProvider) {
        return new AuthInterceptor_Factory(tokenProvider);
    }

    public static AuthInterceptor newInstance(TokenProvider tokenProvider) {
        return new AuthInterceptor(tokenProvider);
    }
}
