package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory implements Factory<GoingAshoreInfoAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardGoingAshoreInfoModule module;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory(DclOnBoardGoingAshoreInfoModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GoingAshoreInfoAnalytics m1298get() {
        return provideGoingAshoreInfoAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static GoingAshoreInfoAnalytics provideGoingAshoreInfoAnalytics(DclOnBoardGoingAshoreInfoModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (GoingAshoreInfoAnalytics) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoAnalytics(dclOnBoardAnalyticsHelper));
    }
}
