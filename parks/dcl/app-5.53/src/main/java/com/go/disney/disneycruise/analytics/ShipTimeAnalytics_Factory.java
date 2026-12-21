package com.go.disney.disneycruise.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipTimeAnalytics_Factory implements Factory<ShipTimeAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private ShipTimeAnalytics_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipTimeAnalytics m13get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static ShipTimeAnalytics_Factory create(Provider<AppMetricsHelper> provider) {
        return new ShipTimeAnalytics_Factory(provider);
    }

    public static ShipTimeAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new ShipTimeAnalytics(appMetricsHelper);
    }
}
