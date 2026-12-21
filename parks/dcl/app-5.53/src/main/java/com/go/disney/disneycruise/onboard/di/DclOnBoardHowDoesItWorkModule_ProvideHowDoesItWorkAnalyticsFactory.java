package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory implements Factory<HowDoesItWorkAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardHowDoesItWorkModule module;

    private DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory(DclOnBoardHowDoesItWorkModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HowDoesItWorkAnalytics m1414get() {
        return provideHowDoesItWorkAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory create(DclOnBoardHowDoesItWorkModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardHowDoesItWorkModule_ProvideHowDoesItWorkAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static HowDoesItWorkAnalytics provideHowDoesItWorkAnalytics(DclOnBoardHowDoesItWorkModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (HowDoesItWorkAnalytics) Preconditions.checkNotNullFromProvides(instance.provideHowDoesItWorkAnalytics(dclOnBoardAnalyticsHelper));
    }
}
