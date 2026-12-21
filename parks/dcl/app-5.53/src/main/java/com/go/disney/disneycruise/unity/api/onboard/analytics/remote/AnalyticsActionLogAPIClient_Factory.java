package com.go.disney.disneycruise.unity.api.onboard.analytics.remote;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AnalyticsActionLogAPIClient_Factory implements Factory<AnalyticsActionLogAPIClient> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private AnalyticsActionLogAPIClient_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.onBoardAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsActionLogAPIClient m1666get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.onBoardAnalyticsHelperProvider.get());
    }

    public static AnalyticsActionLogAPIClient_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new AnalyticsActionLogAPIClient_Factory(provider);
    }

    public static AnalyticsActionLogAPIClient newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new AnalyticsActionLogAPIClient(dclOnBoardAnalyticsHelper);
    }
}
