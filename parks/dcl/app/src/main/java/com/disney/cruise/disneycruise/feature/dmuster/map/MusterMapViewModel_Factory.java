package com.disney.cruise.disneycruise.feature.dmuster.map;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MusterMapViewModel_Factory implements Factory<MusterMapViewModel> {
    private final Provider<MusterDrillAnalytics> mapAnalyticsProvider;
    private final Provider<MusterDrillRepository> musterDrillRepositoryProvider;
    private final Provider<MusterMapNewRelicHandler> musterMapNewRelicHandlerProvider;

    private MusterMapViewModel_Factory(Provider<MusterDrillAnalytics> mapAnalyticsProvider, Provider<MusterMapNewRelicHandler> musterMapNewRelicHandlerProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider) {
        this.mapAnalyticsProvider = mapAnalyticsProvider;
        this.musterMapNewRelicHandlerProvider = musterMapNewRelicHandlerProvider;
        this.musterDrillRepositoryProvider = musterDrillRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public MusterMapViewModel get() {
        return newInstance(this.mapAnalyticsProvider.get(), this.musterMapNewRelicHandlerProvider.get(), this.musterDrillRepositoryProvider.get());
    }

    public static MusterMapViewModel_Factory create(Provider<MusterDrillAnalytics> mapAnalyticsProvider, Provider<MusterMapNewRelicHandler> musterMapNewRelicHandlerProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider) {
        return new MusterMapViewModel_Factory(mapAnalyticsProvider, musterMapNewRelicHandlerProvider, musterDrillRepositoryProvider);
    }

    public static MusterMapViewModel newInstance(MusterDrillAnalytics mapAnalytics, MusterMapNewRelicHandler musterMapNewRelicHandler, MusterDrillRepository musterDrillRepository) {
        return new MusterMapViewModel(mapAnalytics, musterMapNewRelicHandler, musterDrillRepository);
    }
}
