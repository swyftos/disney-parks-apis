package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory implements Factory<HelpCenterAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardHelpCenterModule module;

    private DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory(DclOnBoardHelpCenterModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public HelpCenterAnalytics get() {
        return provideHelpCenterAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory create(DclOnBoardHelpCenterModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardHelpCenterModule_ProvideHelpCenterAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static HelpCenterAnalytics provideHelpCenterAnalytics(DclOnBoardHelpCenterModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (HelpCenterAnalytics) Preconditions.checkNotNullFromProvides(instance.provideHelpCenterAnalytics(dclOnBoardAnalyticsHelper));
    }
}
