package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceTakeoverViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnboardEServicesModule_ProvideRoomServiceTakeOverViewModelFactoryFactory implements Factory<RoomServiceTakeoverViewModelFactory> {
    private final Provider<EservicesMetricsAnalytics> analyticsProvider;
    private final DclOnboardEServicesModule module;
    private final Provider<RoomServiceTakeoverRepository> roomServiceTakeoverRepositoryProvider;

    private DclOnboardEServicesModule_ProvideRoomServiceTakeOverViewModelFactoryFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceTakeoverRepository> provider, Provider<EservicesMetricsAnalytics> provider2) {
        this.module = dclOnboardEServicesModule;
        this.roomServiceTakeoverRepositoryProvider = provider;
        this.analyticsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public RoomServiceTakeoverViewModelFactory get() {
        return provideRoomServiceTakeOverViewModelFactory(this.module, this.roomServiceTakeoverRepositoryProvider.get(), this.analyticsProvider.get());
    }

    public static DclOnboardEServicesModule_ProvideRoomServiceTakeOverViewModelFactoryFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<RoomServiceTakeoverRepository> provider, Provider<EservicesMetricsAnalytics> provider2) {
        return new DclOnboardEServicesModule_ProvideRoomServiceTakeOverViewModelFactoryFactory(dclOnboardEServicesModule, provider, provider2);
    }

    public static RoomServiceTakeoverViewModelFactory provideRoomServiceTakeOverViewModelFactory(DclOnboardEServicesModule dclOnboardEServicesModule, RoomServiceTakeoverRepository roomServiceTakeoverRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics) {
        return (RoomServiceTakeoverViewModelFactory) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.provideRoomServiceTakeOverViewModelFactory(roomServiceTakeoverRepository, eservicesMetricsAnalytics));
    }
}
