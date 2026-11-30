package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory implements Factory<RoomServiceViewModelFactory> {
    private final DclOnboardEServicesModule module;
    private final Provider<RoomServiceRepository> roomServiceRepositoryProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceRepository> provider) {
        this.module = dclOnboardEServicesModule;
        this.roomServiceRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public RoomServiceViewModelFactory get() {
        return provideRoomServiceViewModelFactory(this.module, this.roomServiceRepositoryProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceRepository> provider) {
        return new DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory(dclOnboardEServicesModule, provider);
    }

    public static RoomServiceViewModelFactory provideRoomServiceViewModelFactory(DclOnboardEServicesModule dclOnboardEServicesModule, RoomServiceRepository roomServiceRepository) {
        return (RoomServiceViewModelFactory) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceViewModelFactory(roomServiceRepository));
    }
}
