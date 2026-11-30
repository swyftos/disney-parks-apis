package com.go.disney.disneycruise.onboard.folio.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioMetricsAnalytics_Factory implements Factory<FolioMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private FolioMetricsAnalytics_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FolioMetricsAnalytics get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static FolioMetricsAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new FolioMetricsAnalytics_Factory(appMetricsHelperProvider);
    }

    public static FolioMetricsAnalytics newInstance(AppMetricsHelper appMetricsHelper) {
        return new FolioMetricsAnalytics(appMetricsHelper);
    }
}
