package com.go.disney.disneycruise.chat.data.remote.smack.xepd002;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MinorDeactivationManager_Factory implements Factory<MinorDeactivationManager> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;

    private MinorDeactivationManager_Factory(Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.guestDataProvider = guestDataProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MinorDeactivationManager m616get() {
        return newInstance((GuestData) this.guestDataProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static MinorDeactivationManager_Factory create(Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new MinorDeactivationManager_Factory(guestDataProvider, chatMetricsAnalyticsProvider);
    }

    public static MinorDeactivationManager newInstance(GuestData guestData, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new MinorDeactivationManager(guestData, chatMetricsAnalytics);
    }
}
