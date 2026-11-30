package com.disney.wdpro.guestphotolib.services;

import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoApiClientImpl_Factory implements Factory {
    private final Provider<GuestPhotoEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public GuestPhotoApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<GuestPhotoEnvironment> provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static GuestPhotoApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<GuestPhotoEnvironment> provider2) {
        return new GuestPhotoApiClientImpl_Factory(provider, provider2);
    }

    public static GuestPhotoApiClientImpl newGuestPhotoApiClientImpl(OAuthApiClient oAuthApiClient, GuestPhotoEnvironment guestPhotoEnvironment) {
        return new GuestPhotoApiClientImpl(oAuthApiClient, guestPhotoEnvironment);
    }

    public static GuestPhotoApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<GuestPhotoEnvironment> provider2) {
        return new GuestPhotoApiClientImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public GuestPhotoApiClientImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
