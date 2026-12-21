package com.disney.cruise.disneycruise.feature.dmuster;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterLandingNewRelicHandler_Factory implements Factory<MusterLandingNewRelicHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<OnBoardDclRouter> onBoardDclRouterProvider;

    private MusterLandingNewRelicHandler_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.onBoardDclRouterProvider = onBoardDclRouterProvider;
    }

    @Override // javax.inject.Provider
    public MusterLandingNewRelicHandler get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.onBoardDclRouterProvider.get());
    }

    public static MusterLandingNewRelicHandler_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider) {
        return new MusterLandingNewRelicHandler_Factory(appMetricsHelperProvider, onBoardDclRouterProvider);
    }

    public static MusterLandingNewRelicHandler newInstance(AppMetricsHelper appMetricsHelper, OnBoardDclRouter onBoardDclRouter) {
        return new MusterLandingNewRelicHandler(appMetricsHelper, onBoardDclRouter);
    }
}
