package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory implements Factory<SpotlightAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardSpotlightModule module;

    private DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory(DclOnBoardSpotlightModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpotlightAnalytics m1316get() {
        return provideSpotlightAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory create(DclOnBoardSpotlightModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static SpotlightAnalytics provideSpotlightAnalytics(DclOnBoardSpotlightModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (SpotlightAnalytics) Preconditions.checkNotNullFromProvides(instance.provideSpotlightAnalytics(dclOnBoardAnalyticsHelper));
    }
}
