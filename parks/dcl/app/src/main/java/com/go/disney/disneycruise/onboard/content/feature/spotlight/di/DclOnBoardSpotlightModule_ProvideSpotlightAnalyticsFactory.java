package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory implements Factory<SpotlightAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardSpotlightModule module;

    private DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory(DclOnBoardSpotlightModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public SpotlightAnalytics get() {
        return provideSpotlightAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory create(DclOnBoardSpotlightModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardSpotlightModule_ProvideSpotlightAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static SpotlightAnalytics provideSpotlightAnalytics(DclOnBoardSpotlightModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (SpotlightAnalytics) Preconditions.checkNotNullFromProvides(instance.provideSpotlightAnalytics(dclOnBoardAnalyticsHelper));
    }
}
