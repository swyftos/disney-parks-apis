package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PlayReportingEventsImpl_Factory implements Factory<PlayReportingEventsImpl> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private PlayReportingEventsImpl_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayReportingEventsImpl m1448get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static PlayReportingEventsImpl_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new PlayReportingEventsImpl_Factory(appMetricsHelperProvider);
    }

    public static PlayReportingEventsImpl newInstance(AppMetricsHelper appMetricsHelper) {
        return new PlayReportingEventsImpl(appMetricsHelper);
    }
}
