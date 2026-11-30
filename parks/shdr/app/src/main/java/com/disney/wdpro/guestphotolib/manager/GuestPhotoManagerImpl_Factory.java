package com.disney.wdpro.guestphotolib.manager;

import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoManagerImpl_Factory implements Factory {
    private final Provider<GuestPhotoApiClient> apiClientProvider;

    public GuestPhotoManagerImpl_Factory(Provider<GuestPhotoApiClient> provider) {
        this.apiClientProvider = provider;
    }

    public static GuestPhotoManagerImpl_Factory create(Provider<GuestPhotoApiClient> provider) {
        return new GuestPhotoManagerImpl_Factory(provider);
    }

    public static GuestPhotoManagerImpl newGuestPhotoManagerImpl(GuestPhotoApiClient guestPhotoApiClient) {
        return new GuestPhotoManagerImpl(guestPhotoApiClient);
    }

    public static GuestPhotoManagerImpl provideInstance(Provider<GuestPhotoApiClient> provider) {
        return new GuestPhotoManagerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public GuestPhotoManagerImpl get() {
        return provideInstance(this.apiClientProvider);
    }
}
