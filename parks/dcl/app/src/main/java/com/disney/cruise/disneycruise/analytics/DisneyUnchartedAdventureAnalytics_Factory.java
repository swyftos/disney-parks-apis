package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DisneyUnchartedAdventureAnalytics_Factory implements Factory<DisneyUnchartedAdventureAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider;

    private DisneyUnchartedAdventureAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedAdventureAnalytics get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static DisneyUnchartedAdventureAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        return new DisneyUnchartedAdventureAnalytics_Factory(analyticsHelperProvider);
    }

    public static DisneyUnchartedAdventureAnalytics newInstance(DclOnBoardAnalyticsHelper analyticsHelper) {
        return new DisneyUnchartedAdventureAnalytics(analyticsHelper);
    }
}
