package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory implements Factory<RoomServiceViewModelFactory> {
    private final DclOnboardEServicesModule module;
    private final Provider<RoomServiceRepository> roomServiceRepositoryProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceRepository> provider) {
        this.module = dclOnboardEServicesModule;
        this.roomServiceRepositoryProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomServiceViewModelFactory m1425get() {
        return provideRoomServiceViewModelFactory(this.module, (RoomServiceRepository) this.roomServiceRepositoryProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceRepository> provider) {
        return new DclOnboardEServicesModule_ProvideRoomServiceViewModelFactoryFactory(dclOnboardEServicesModule, provider);
    }

    public static RoomServiceViewModelFactory provideRoomServiceViewModelFactory(DclOnboardEServicesModule dclOnboardEServicesModule, RoomServiceRepository roomServiceRepository) {
        return (RoomServiceViewModelFactory) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceViewModelFactory(roomServiceRepository));
    }
}
