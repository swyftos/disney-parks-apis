package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory implements Factory<ShipTipsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardShipTipsModule module;

    private DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory(DclOnBoardShipTipsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public ShipTipsAnalytics get() {
        return provideShipTipsAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory create(DclOnBoardShipTipsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static ShipTipsAnalytics provideShipTipsAnalytics(DclOnBoardShipTipsModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (ShipTipsAnalytics) Preconditions.checkNotNullFromProvides(instance.provideShipTipsAnalytics(dclOnBoardAnalyticsHelper));
    }
}
