package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory implements Factory<HelpCenterAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardHelpCenterModule module;

    private DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory(DclOnBoardHelpCenterModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HelpCenterAnalytics m1305get() {
        return provideHelpCenterAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory create(DclOnBoardHelpCenterModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static HelpCenterAnalytics provideHelpCenterAnalytics(DclOnBoardHelpCenterModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (HelpCenterAnalytics) Preconditions.checkNotNullFromProvides(instance.provideHelpCenterAnalytics(dclOnBoardAnalyticsHelper));
    }
}
