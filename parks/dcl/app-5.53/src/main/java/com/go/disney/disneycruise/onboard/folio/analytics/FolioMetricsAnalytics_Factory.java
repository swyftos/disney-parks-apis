package com.go.disney.disneycruise.onboard.folio.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioMetricsAnalytics_Factory implements Factory<FolioMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private FolioMetricsAnalytics_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioMetricsAnalytics m1501get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static FolioMetricsAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new FolioMetricsAnalytics_Factory(appMetricsHelperProvider);
    }

    public static FolioMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new FolioMetricsAnalytics(appMetricsHelper);
    }
}
