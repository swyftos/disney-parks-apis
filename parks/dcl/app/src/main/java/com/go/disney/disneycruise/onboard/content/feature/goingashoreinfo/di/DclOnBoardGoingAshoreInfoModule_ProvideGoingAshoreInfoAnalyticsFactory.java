package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory implements Factory<GoingAshoreInfoAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardGoingAshoreInfoModule module;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory(DclOnBoardGoingAshoreInfoModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public GoingAshoreInfoAnalytics get() {
        return provideGoingAshoreInfoAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static GoingAshoreInfoAnalytics provideGoingAshoreInfoAnalytics(DclOnBoardGoingAshoreInfoModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (GoingAshoreInfoAnalytics) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoAnalytics(dclOnBoardAnalyticsHelper));
    }
}
