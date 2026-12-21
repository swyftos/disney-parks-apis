package com.go.disney.disneycruise.chat.data.remote.smack;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class XMPPConnectionHelper_Factory implements Factory<XMPPConnectionHelper> {
    private final Provider<ParkAppConfiguration> appConfigurationProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private XMPPConnectionHelper_Factory(Provider<UserDataValues> userDataValuesProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ParkAppConfiguration> appConfigurationProvider) {
        this.userDataValuesProvider = userDataValuesProvider;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.appConfigurationProvider = appConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public XMPPConnectionHelper m600get() {
        return newInstance((UserDataValues) this.userDataValuesProvider.get(), (SmackConfigValues) this.smackConfigValuesProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (ParkAppConfiguration) this.appConfigurationProvider.get());
    }

    public static XMPPConnectionHelper_Factory create(Provider<UserDataValues> userDataValuesProvider, Provider<SmackConfigValues> smackConfigValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ParkAppConfiguration> appConfigurationProvider) {
        return new XMPPConnectionHelper_Factory(userDataValuesProvider, smackConfigValuesProvider, chatMetricsAnalyticsProvider, appConfigurationProvider);
    }

    public static XMPPConnectionHelper newInstance(UserDataValues userDataValues, SmackConfigValues smackConfigValues, ChatMetricsAnalytics chatMetricsAnalytics, ParkAppConfiguration appConfiguration) {
        return new XMPPConnectionHelper(userDataValues, smackConfigValues, chatMetricsAnalytics, appConfiguration);
    }
}
