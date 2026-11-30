package com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeckPlansAnalytics_Factory implements Factory<DeckPlansAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private DeckPlansAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public DeckPlansAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DeckPlansAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DeckPlansAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static DeckPlansAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new DeckPlansAnalytics(dclOnBoardAnalyticsHelper);
    }
}
