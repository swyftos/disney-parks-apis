package com.go.disney.disneycruise.chat.data.remote.smack.xepd002;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MinorDeactivationManager_Factory implements Factory<MinorDeactivationManager> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;

    private MinorDeactivationManager_Factory(Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.guestDataProvider = guestDataProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public MinorDeactivationManager get() {
        return newInstance(this.guestDataProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static MinorDeactivationManager_Factory create(Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new MinorDeactivationManager_Factory(guestDataProvider, chatMetricsAnalyticsProvider);
    }

    public static MinorDeactivationManager newInstance(GuestData guestData, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new MinorDeactivationManager(guestData, chatMetricsAnalytics);
    }
}
