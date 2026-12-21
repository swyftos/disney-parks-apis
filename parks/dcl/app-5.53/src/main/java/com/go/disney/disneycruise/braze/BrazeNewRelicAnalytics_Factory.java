package com.go.disney.disneycruise.braze;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class BrazeNewRelicAnalytics_Factory implements Factory<BrazeNewRelicAnalytics> {
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private BrazeNewRelicAnalytics_Factory(Provider<NewRelicAnalyticsHelper> provider) {
        this.newRelicAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BrazeNewRelicAnalytics m561get() {
        return newInstance((NewRelicAnalyticsHelper) this.newRelicAnalyticsHelperProvider.get());
    }

    public static BrazeNewRelicAnalytics_Factory create(Provider<NewRelicAnalyticsHelper> provider) {
        return new BrazeNewRelicAnalytics_Factory(provider);
    }

    public static BrazeNewRelicAnalytics newInstance(NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return new BrazeNewRelicAnalytics(newRelicAnalyticsHelper);
    }
}
