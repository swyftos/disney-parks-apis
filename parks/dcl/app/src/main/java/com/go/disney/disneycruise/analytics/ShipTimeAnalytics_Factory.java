package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ShipTimeAnalytics_Factory implements Factory<ShipTimeAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private ShipTimeAnalytics_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public ShipTimeAnalytics get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static ShipTimeAnalytics_Factory create(Provider<AppMetricsHelper> provider) {
        return new ShipTimeAnalytics_Factory(provider);
    }

    public static ShipTimeAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new ShipTimeAnalytics(appMetricsHelper);
    }
}
