package com.go.disney.disneycruise.onboard.folio.data.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioNewRelicHandler_Factory implements Factory<FolioNewRelicHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private FolioNewRelicHandler_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.guestDataProvider = guestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioNewRelicHandler m1504get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static FolioNewRelicHandler_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        return new FolioNewRelicHandler_Factory(appMetricsHelperProvider, guestDataProvider);
    }

    public static FolioNewRelicHandler newInstance(AppMetricsHelper appMetricsHelper, GuestData guestData) {
        return new FolioNewRelicHandler(appMetricsHelper, guestData);
    }
}
