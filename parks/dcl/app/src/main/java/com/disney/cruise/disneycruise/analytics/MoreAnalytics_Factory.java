package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MoreAnalytics_Factory implements Factory<MoreAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;

    private MoreAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    @Override // javax.inject.Provider
    public MoreAnalytics get() {
        return newInstance(this.helperProvider.get());
    }

    public static MoreAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        return new MoreAnalytics_Factory(helperProvider);
    }

    public static MoreAnalytics newInstance(DclOnBoardAnalyticsHelper helper) {
        return new MoreAnalytics(helper);
    }
}
