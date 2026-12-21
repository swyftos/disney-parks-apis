package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory implements Factory<RoomServiceRepository> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnboardEServicesModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2) {
        this.module = dclOnboardEServicesModule;
        this.remoteConfigProvider = provider;
        this.guestDataProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomServiceRepository m1422get() {
        return provideRoomServiceRepository(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2) {
        return new DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory(dclOnboardEServicesModule, provider, provider2);
    }

    public static RoomServiceRepository provideRoomServiceRepository(DclOnboardEServicesModule dclOnboardEServicesModule, RemoteConfig remoteConfig, GuestData guestData) {
        return (RoomServiceRepository) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceRepository(remoteConfig, guestData));
    }
}
