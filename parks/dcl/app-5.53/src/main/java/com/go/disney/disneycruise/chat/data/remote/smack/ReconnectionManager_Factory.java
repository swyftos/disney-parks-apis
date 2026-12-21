package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReconnectionManager_Factory implements Factory<ReconnectionManager> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<Long> fixedReconnectionDelayProvider;

    private ReconnectionManager_Factory(Provider<Long> fixedReconnectionDelayProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.fixedReconnectionDelayProvider = fixedReconnectionDelayProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReconnectionManager m597get() {
        return newInstance(((Long) this.fixedReconnectionDelayProvider.get()).longValue(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ReconnectionManager_Factory create(Provider<Long> fixedReconnectionDelayProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ReconnectionManager_Factory(fixedReconnectionDelayProvider, chatMetricsAnalyticsProvider);
    }

    public static ReconnectionManager newInstance(long fixedReconnectionDelay, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ReconnectionManager(fixedReconnectionDelay, chatMetricsAnalytics);
    }
}
