package com.disney.wdpro.guestphotolib.services;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestImageHttpClient_Factory implements Factory {
    private final Provider<AuthenticationManager> authManagerProvider;

    public GuestImageHttpClient_Factory(Provider<AuthenticationManager> provider) {
        this.authManagerProvider = provider;
    }

    public static GuestImageHttpClient_Factory create(Provider<AuthenticationManager> provider) {
        return new GuestImageHttpClient_Factory(provider);
    }

    public static GuestImageHttpClient newGuestImageHttpClient(AuthenticationManager authenticationManager) {
        return new GuestImageHttpClient(authenticationManager);
    }

    public static GuestImageHttpClient provideInstance(Provider<AuthenticationManager> provider) {
        return new GuestImageHttpClient(provider.get());
    }

    @Override // javax.inject.Provider
    public GuestImageHttpClient get() {
        return provideInstance(this.authManagerProvider);
    }
}
