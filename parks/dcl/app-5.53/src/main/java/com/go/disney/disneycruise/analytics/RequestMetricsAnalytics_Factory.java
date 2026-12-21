package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RequestMetricsAnalytics_Factory implements Factory<RequestMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private RequestMetricsAnalytics_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequestMetricsAnalytics m12get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static RequestMetricsAnalytics_Factory create(Provider<AppMetricsHelper> provider) {
        return new RequestMetricsAnalytics_Factory(provider);
    }

    public static RequestMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new RequestMetricsAnalytics(appMetricsHelper);
    }
}
