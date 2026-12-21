package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestRepository m1391get() {
        return provideGuestRepository(this.module, (GuestApiClient) this.guestApiClientProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGuestRepositoryFactory create(DclOnBoardCommonsModule module, Provider<GuestApiClient> guestApiClientProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider) {
        return new DclOnBoardCommonsModule_ProvideGuestRepositoryFactory(module, guestApiClientProvider, voyageShipDataProvider, guestDataProvider);
    }

    public static GuestRepository provideGuestRepository(DclOnBoardCommonsModule instance, GuestApiClient guestApiClient, VoyageShipData voyageShipData, GuestData guestData) {
        return (GuestRepository) Preconditions.checkNotNullFromProvides(instance.provideGuestRepository(guestApiClient, voyageShipData, guestData));
    }
}
