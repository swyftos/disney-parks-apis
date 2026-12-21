package com.go.disney.disneycruise.onboard.eservices.di;

import android.content.Context;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServicesCacheFactory implements Factory<RoomServiceSettings> {
    private final Provider<Context> contextProvider;
    private final DclOnboardEServicesModule module;

    private DclOnboardEServicesModule_ProvideRoomServicesCacheFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<Context> provider) {
        this.module = dclOnboardEServicesModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomServiceSettings m1426get() {
        return provideRoomServicesCache(this.module, (Context) this.contextProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServicesCacheFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<Context> provider) {
        return new DclOnboardEServicesModule_ProvideRoomServicesCacheFactory(dclOnboardEServicesModule, provider);
    }

    public static RoomServiceSettings provideRoomServicesCache(DclOnboardEServicesModule dclOnboardEServicesModule, Context context) {
        return (RoomServiceSettings) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServicesCache(context));
    }
}
