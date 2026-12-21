package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory implements Factory<ShipTipsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardShipTipsModule module;

    private DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory(DclOnBoardShipTipsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipTipsAnalytics m1313get() {
        return provideShipTipsAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory create(DclOnBoardShipTipsModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static ShipTipsAnalytics provideShipTipsAnalytics(DclOnBoardShipTipsModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (ShipTipsAnalytics) Preconditions.checkNotNullFromProvides(instance.provideShipTipsAnalytics(dclOnBoardAnalyticsHelper));
    }
}
