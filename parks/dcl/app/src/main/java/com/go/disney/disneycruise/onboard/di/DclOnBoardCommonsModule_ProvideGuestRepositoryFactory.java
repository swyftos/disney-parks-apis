package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGuestRepositoryFactory implements Factory<GuestRepository> {
    private final Provider<GuestApiClient> guestApiClientProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideGuestRepositoryFactory(DclOnBoardCommonsModule module, Provider<GuestApiClient> guestApiClientProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider) {
        this.module = module;
        this.guestApiClientProvider = guestApiClientProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public GuestRepository get() {
        return provideGuestRepository(this.module, this.guestApiClientProvider.get(), this.voyageShipDataProvider.get(), this.guestDataProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGuestRepositoryFactory create(DclOnBoardCommonsModule module, Provider<GuestApiClient> guestApiClientProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider) {
        return new DclOnBoardCommonsModule_ProvideGuestRepositoryFactory(module, guestApiClientProvider, voyageShipDataProvider, guestDataProvider);
    }

    public static GuestRepository provideGuestRepository(DclOnBoardCommonsModule instance, GuestApiClient guestApiClient, VoyageShipData voyageShipData, GuestData guestData) {
        return (GuestRepository) Preconditions.checkNotNullFromProvides(instance.provideGuestRepository(guestApiClient, voyageShipData, guestData));
    }
}
