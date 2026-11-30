package com.go.disney.disneycruise.onboard.eservices.di;

import android.content.Context;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServicesCacheFactory implements Factory<RoomServiceSettings> {
    private final Provider<Context> contextProvider;
    private final DclOnboardEServicesModule module;

    private DclOnboardEServicesModule_ProvideRoomServicesCacheFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<Context> provider) {
        this.module = dclOnboardEServicesModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public RoomServiceSettings get() {
        return provideRoomServicesCache(this.module, this.contextProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServicesCacheFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<Context> provider) {
        return new DclOnboardEServicesModule_ProvideRoomServicesCacheFactory(dclOnboardEServicesModule, provider);
    }

    public static RoomServiceSettings provideRoomServicesCache(DclOnboardEServicesModule dclOnboardEServicesModule, Context context) {
        return (RoomServiceSettings) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServicesCache(context));
    }
}
