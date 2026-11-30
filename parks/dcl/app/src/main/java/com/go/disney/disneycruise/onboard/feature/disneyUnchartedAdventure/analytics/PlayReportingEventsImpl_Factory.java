package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PlayReportingEventsImpl_Factory implements Factory<PlayReportingEventsImpl> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private PlayReportingEventsImpl_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public PlayReportingEventsImpl get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static PlayReportingEventsImpl_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new PlayReportingEventsImpl_Factory(appMetricsHelperProvider);
    }

    public static PlayReportingEventsImpl newInstance(AppMetricsHelper appMetricsHelper) {
        return new PlayReportingEventsImpl(appMetricsHelper);
    }
}
