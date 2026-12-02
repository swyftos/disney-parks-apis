package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class PrePopulationAnalytics_Factory implements Factory<PrePopulationAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private PrePopulationAnalytics_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public PrePopulationAnalytics get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static PrePopulationAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new PrePopulationAnalytics_Factory(appMetricsHelperProvider);
    }

    public static PrePopulationAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new PrePopulationAnalytics(appMetricsHelper);
    }
}
