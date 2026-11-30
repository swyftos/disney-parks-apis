package com.go.disney.disneycruise.chat.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatGroupContactDetailsAnalytics_Factory implements Factory<ChatGroupContactDetailsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private ChatGroupContactDetailsAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public ChatGroupContactDetailsAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static ChatGroupContactDetailsAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new ChatGroupContactDetailsAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static ChatGroupContactDetailsAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new ChatGroupContactDetailsAnalytics(dclOnBoardAnalyticsHelper);
    }
}
