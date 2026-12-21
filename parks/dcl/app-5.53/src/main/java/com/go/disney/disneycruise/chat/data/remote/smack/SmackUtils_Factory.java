package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SmackUtils_Factory implements Factory<SmackUtils> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;

    private SmackUtils_Factory(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SmackUtils m599get() {
        return newInstance((SmackConfigValues) this.smackConfigValuesProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static SmackUtils_Factory create(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new SmackUtils_Factory(smackConfigValuesProvider, chatMetricsAnalyticsProvider);
    }

    public static SmackUtils newInstance(SmackConfigValues smackConfigValues, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new SmackUtils(smackConfigValues, chatMetricsAnalytics);
    }
}
