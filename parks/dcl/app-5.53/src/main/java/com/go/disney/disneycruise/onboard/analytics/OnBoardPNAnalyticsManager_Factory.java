package com.go.disney.disneycruise.onboard.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardPNAnalyticsManager_Factory implements Factory<OnBoardPNAnalyticsManager> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private OnBoardPNAnalyticsManager_Factory(Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider) {
        this.onBoardAnalyticsHelperProvider = onBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardPNAnalyticsManager m1164get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.onBoardAnalyticsHelperProvider.get());
    }

    public static OnBoardPNAnalyticsManager_Factory create(Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider) {
        return new OnBoardPNAnalyticsManager_Factory(onBoardAnalyticsHelperProvider);
    }

    public static OnBoardPNAnalyticsManager newInstance(DclOnBoardAnalyticsHelper onBoardAnalyticsHelper) {
        return new OnBoardPNAnalyticsManager(onBoardAnalyticsHelper);
    }
}
