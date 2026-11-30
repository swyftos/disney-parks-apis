package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PushNotificationsAnalytics_Factory implements Factory<PushNotificationsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private PushNotificationsAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public PushNotificationsAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static PushNotificationsAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new PushNotificationsAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static PushNotificationsAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PushNotificationsAnalytics(dclOnBoardAnalyticsHelper);
    }
}
