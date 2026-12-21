package com.disney.cruise.disneycruise.di.photopass;

import com.disney.wdpro.photopassdownloads.network.TokenProvider;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory implements Factory<TokenProvider> {
    private final Provider<GuestData> guestDataProvider;
    private final DclPhotoPassDownloadsModule module;

    private DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory(DclPhotoPassDownloadsModule module, Provider<GuestData> guestDataProvider) {
        this.module = module;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public TokenProvider get() {
        return providesTokenProvider(this.module, this.guestDataProvider.get());
    }

    public static DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory create(DclPhotoPassDownloadsModule module, Provider<GuestData> guestDataProvider) {
        return new DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory(module, guestDataProvider);
    }

    public static TokenProvider providesTokenProvider(DclPhotoPassDownloadsModule instance, GuestData guestData) {
        return (TokenProvider) Preconditions.checkNotNullFromProvides(instance.providesTokenProvider(guestData));
    }
}
