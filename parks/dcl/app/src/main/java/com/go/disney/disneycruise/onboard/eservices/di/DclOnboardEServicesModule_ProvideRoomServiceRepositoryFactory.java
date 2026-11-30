package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory implements Factory<RoomServiceRepository> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnboardEServicesModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2) {
        this.module = dclOnboardEServicesModule;
        this.remoteConfigProvider = provider;
        this.guestDataProvider = provider2;
    }

    @Override // javax.inject.Provider
    public RoomServiceRepository get() {
        return provideRoomServiceRepository(this.module, this.remoteConfigProvider.get(), this.guestDataProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2) {
        return new DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory(dclOnboardEServicesModule, provider, provider2);
    }

    public static RoomServiceRepository provideRoomServiceRepository(DclOnboardEServicesModule dclOnboardEServicesModule, RemoteConfig remoteConfig, GuestData guestData) {
        return (RoomServiceRepository) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceRepository(remoteConfig, guestData));
    }
}
