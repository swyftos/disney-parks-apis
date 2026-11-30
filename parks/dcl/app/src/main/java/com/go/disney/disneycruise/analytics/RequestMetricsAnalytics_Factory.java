package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RequestMetricsAnalytics_Factory implements Factory<RequestMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private RequestMetricsAnalytics_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public RequestMetricsAnalytics get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static RequestMetricsAnalytics_Factory create(Provider<AppMetricsHelper> provider) {
        return new RequestMetricsAnalytics_Factory(provider);
    }

    public static RequestMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new RequestMetricsAnalytics(appMetricsHelper);
    }
}
