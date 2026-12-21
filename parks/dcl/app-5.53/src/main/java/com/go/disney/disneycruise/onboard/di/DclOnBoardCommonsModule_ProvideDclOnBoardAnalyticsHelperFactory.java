package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDclOnBoardAnalyticsHelperFactory implements Factory<DclOnBoardAnalyticsHelper> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideDclOnBoardAnalyticsHelperFactory(DclOnBoardCommonsModule module, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider) {
        this.module = module;
        this.adobeAnalyticsHelperProvider = adobeAnalyticsHelperProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclOnBoardAnalyticsHelper m1377get() {
        return provideDclOnBoardAnalyticsHelper(this.module, (AdobeAnalyticsHelper) this.adobeAnalyticsHelperProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDclOnBoardAnalyticsHelperFactory create(DclOnBoardCommonsModule module, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider) {
        return new DclOnBoardCommonsModule_ProvideDclOnBoardAnalyticsHelperFactory(module, adobeAnalyticsHelperProvider, voyageShipDataProvider, guestDataProvider);
    }

    public static DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper(DclOnBoardCommonsModule instance, AdobeAnalyticsHelper adobeAnalyticsHelper, VoyageShipData voyageShipData, GuestData guestData) {
        return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromProvides(instance.provideDclOnBoardAnalyticsHelper(adobeAnalyticsHelper, voyageShipData, guestData));
    }
}
