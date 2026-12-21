package com.disney.cruise.disneycruise.feature.more.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenNewRelicHandler_Factory implements Factory<MoreScreenNewRelicHandler> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private MoreScreenNewRelicHandler_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public MoreScreenNewRelicHandler get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.guestDataProvider.get());
    }

    public static MoreScreenNewRelicHandler_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<GuestData> guestDataProvider) {
        return new MoreScreenNewRelicHandler_Factory(appMetricsHelperProvider, guestDataProvider);
    }

    public static MoreScreenNewRelicHandler newInstance(AppMetricsHelper appMetricsHelper, GuestData guestData) {
        return new MoreScreenNewRelicHandler(appMetricsHelper, guestData);
    }
}
