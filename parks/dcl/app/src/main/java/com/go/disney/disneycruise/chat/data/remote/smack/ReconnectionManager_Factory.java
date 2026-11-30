package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReconnectionManager_Factory implements Factory<ReconnectionManager> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<Long> fixedReconnectionDelayProvider;

    private ReconnectionManager_Factory(Provider<Long> fixedReconnectionDelayProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.fixedReconnectionDelayProvider = fixedReconnectionDelayProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ReconnectionManager get() {
        return newInstance(this.fixedReconnectionDelayProvider.get().longValue(), this.chatMetricsAnalyticsProvider.get());
    }

    public static ReconnectionManager_Factory create(Provider<Long> fixedReconnectionDelayProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ReconnectionManager_Factory(fixedReconnectionDelayProvider, chatMetricsAnalyticsProvider);
    }

    public static ReconnectionManager newInstance(long fixedReconnectionDelay, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ReconnectionManager(fixedReconnectionDelay, chatMetricsAnalytics);
    }
}
