package com.disney.cruise.disneycruise.feature.dmuster;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterLandingViewModel_Factory implements Factory<MusterLandingViewModel> {
    private final Provider<MusterDrillAnalytics> landingAnalyticsProvider;
    private final Provider<MusterDrillRepository> musterDrillRepositoryProvider;
    private final Provider<MusterLandingNewRelicHandler> newRelicHandlerProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private MusterLandingViewModel_Factory(Provider<MusterDrillAnalytics> landingAnalyticsProvider, Provider<MusterLandingNewRelicHandler> newRelicHandlerProvider, Provider<ResourceProvider> resourceProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider) {
        this.landingAnalyticsProvider = landingAnalyticsProvider;
        this.newRelicHandlerProvider = newRelicHandlerProvider;
        this.resourceProvider = resourceProvider;
        this.musterDrillRepositoryProvider = musterDrillRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public MusterLandingViewModel get() {
        return newInstance(this.landingAnalyticsProvider.get(), this.newRelicHandlerProvider.get(), this.resourceProvider.get(), this.musterDrillRepositoryProvider.get());
    }

    public static MusterLandingViewModel_Factory create(Provider<MusterDrillAnalytics> landingAnalyticsProvider, Provider<MusterLandingNewRelicHandler> newRelicHandlerProvider, Provider<ResourceProvider> resourceProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider) {
        return new MusterLandingViewModel_Factory(landingAnalyticsProvider, newRelicHandlerProvider, resourceProvider, musterDrillRepositoryProvider);
    }

    public static MusterLandingViewModel newInstance(MusterDrillAnalytics landingAnalytics, MusterLandingNewRelicHandler newRelicHandler, ResourceProvider resourceProvider, MusterDrillRepository musterDrillRepository) {
        return new MusterLandingViewModel(landingAnalytics, newRelicHandler, resourceProvider, musterDrillRepository);
    }
}
