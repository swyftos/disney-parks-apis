package com.go.disney.disneycruise.onboard.folio.data.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioNewRelicHandler_Factory implements Factory<FolioNewRelicHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private FolioNewRelicHandler_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public FolioNewRelicHandler get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.guestDataProvider.get());
    }

    public static FolioNewRelicHandler_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        return new FolioNewRelicHandler_Factory(appMetricsHelperProvider, guestDataProvider);
    }

    public static FolioNewRelicHandler newInstance(AppMetricsHelper appMetricsHelper, GuestData guestData) {
        return new FolioNewRelicHandler(appMetricsHelper, guestData);
    }
}
