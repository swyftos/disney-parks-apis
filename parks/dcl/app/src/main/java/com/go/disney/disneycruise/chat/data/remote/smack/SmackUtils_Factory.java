package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class SmackUtils_Factory implements Factory<SmackUtils> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;

    private SmackUtils_Factory(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public SmackUtils get() {
        return newInstance(this.smackConfigValuesProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static SmackUtils_Factory create(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new SmackUtils_Factory(smackConfigValuesProvider, chatMetricsAnalyticsProvider);
    }

    public static SmackUtils newInstance(SmackConfigValues smackConfigValues, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new SmackUtils(smackConfigValues, chatMetricsAnalytics);
    }
}
