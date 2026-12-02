package com.disney.cruise.disneycruise.feature.dmuster.walkingdirections;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class WalkingDirectionsViewModel_Factory implements Factory<WalkingDirectionsViewModel> {
    private final Provider<MusterDrillAnalytics> walkingDirectionsAnalyticsProvider;
    private final Provider<WalkingDirectionsNewRelicHandler> walkingDirectionsNewRelicHandlerProvider;

    private WalkingDirectionsViewModel_Factory(Provider<MusterDrillAnalytics> walkingDirectionsAnalyticsProvider, Provider<WalkingDirectionsNewRelicHandler> walkingDirectionsNewRelicHandlerProvider) {
        this.walkingDirectionsAnalyticsProvider = walkingDirectionsAnalyticsProvider;
        this.walkingDirectionsNewRelicHandlerProvider = walkingDirectionsNewRelicHandlerProvider;
    }

    @Override // javax.inject.Provider
    public WalkingDirectionsViewModel get() {
        return newInstance(this.walkingDirectionsAnalyticsProvider.get(), this.walkingDirectionsNewRelicHandlerProvider.get());
    }

    public static WalkingDirectionsViewModel_Factory create(Provider<MusterDrillAnalytics> walkingDirectionsAnalyticsProvider, Provider<WalkingDirectionsNewRelicHandler> walkingDirectionsNewRelicHandlerProvider) {
        return new WalkingDirectionsViewModel_Factory(walkingDirectionsAnalyticsProvider, walkingDirectionsNewRelicHandlerProvider);
    }

    public static WalkingDirectionsViewModel newInstance(MusterDrillAnalytics walkingDirectionsAnalytics, WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler) {
        return new WalkingDirectionsViewModel(walkingDirectionsAnalytics, walkingDirectionsNewRelicHandler);
    }
}
