package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory implements Factory<HowDoesItWorkAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardHowDoesItWorkModule module;

    private DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory(DclOnBoardHowDoesItWorkModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public HowDoesItWorkAnalytics get() {
        return provideHowDoesItWorkAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory create(DclOnBoardHowDoesItWorkModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static HowDoesItWorkAnalytics provideHowDoesItWorkAnalytics(DclOnBoardHowDoesItWorkModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (HowDoesItWorkAnalytics) Preconditions.checkNotNullFromProvides(instance.provideHowDoesItWorkAnalytics(dclOnBoardAnalyticsHelper));
    }
}
