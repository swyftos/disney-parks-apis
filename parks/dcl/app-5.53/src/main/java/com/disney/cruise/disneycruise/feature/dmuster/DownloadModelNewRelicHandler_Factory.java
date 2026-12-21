package com.disney.cruise.disneycruise.feature.dmuster;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DownloadModelNewRelicHandler_Factory implements Factory<DownloadModelNewRelicHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private DownloadModelNewRelicHandler_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public DownloadModelNewRelicHandler get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static DownloadModelNewRelicHandler_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new DownloadModelNewRelicHandler_Factory(appMetricsHelperProvider);
    }

    public static DownloadModelNewRelicHandler newInstance(AppMetricsHelper appMetricsHelper) {
        return new DownloadModelNewRelicHandler(appMetricsHelper);
    }
}
