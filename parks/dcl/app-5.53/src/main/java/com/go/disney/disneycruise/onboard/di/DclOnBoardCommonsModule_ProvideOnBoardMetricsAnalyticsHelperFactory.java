package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardMetricsAnalyticsHelperFactory implements Factory<OnBoardMetricsAnalyticsHelper> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideOnBoardMetricsAnalyticsHelperFactory(DclOnBoardCommonsModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.module = module;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardMetricsAnalyticsHelper m1398get() {
        return provideOnBoardMetricsAnalyticsHelper(this.module, (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardMetricsAnalyticsHelperFactory create(DclOnBoardCommonsModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardMetricsAnalyticsHelperFactory(module, appMetricsHelperProvider);
    }

    public static OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper(DclOnBoardCommonsModule instance, AppMetricsHelper appMetricsHelper) {
        return (OnBoardMetricsAnalyticsHelper) Preconditions.checkNotNullFromProvides(instance.provideOnBoardMetricsAnalyticsHelper(appMetricsHelper));
    }
}
