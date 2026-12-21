package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceTakeOverRepositoryFactory implements Factory<RoomServiceTakeoverRepository> {
    private final DclOnboardEServicesModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RoomServiceSettings> roomServiceSettingsProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceTakeOverRepositoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<RoomServiceSettings> provider2) {
        this.module = dclOnboardEServicesModule;
        this.remoteConfigProvider = provider;
        this.roomServiceSettingsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomServiceTakeoverRepository m1423get() {
        return provideRoomServiceTakeOverRepository(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (RoomServiceSettings) this.roomServiceSettingsProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceTakeOverRepositoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RemoteConfig> provider, Provider<RoomServiceSettings> provider2) {
        return new DclOnboardEServicesModule_ProvideRoomServiceTakeOverRepositoryFactory(dclOnboardEServicesModule, provider, provider2);
    }

    public static RoomServiceTakeoverRepository provideRoomServiceTakeOverRepository(DclOnboardEServicesModule dclOnboardEServicesModule, RemoteConfig remoteConfig, RoomServiceSettings roomServiceSettings) {
        return (RoomServiceTakeoverRepository) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceTakeOverRepository(remoteConfig, roomServiceSettings));
    }
}
