package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MusterDrillAnalytics_Factory implements Factory<MusterDrillAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider;

    private MusterDrillAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public MusterDrillAnalytics get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static MusterDrillAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        return new MusterDrillAnalytics_Factory(analyticsHelperProvider);
    }

    public static MusterDrillAnalytics newInstance(DclOnBoardAnalyticsHelper analyticsHelper) {
        return new MusterDrillAnalytics(analyticsHelper);
    }
}
