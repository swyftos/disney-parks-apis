package com.go.disney.disneycruise.deeplink.manager;

import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeepLinkManagerImpl_Factory implements Factory<DeepLinkManagerImpl> {
    private final Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
    private final Provider<DeepLinkConfig> deepLinkConfigProvider;

    private DeepLinkManagerImpl_Factory(Provider<DeepLinkConfig> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        this.deepLinkConfigProvider = provider;
        this.brazeNewRelicAnalyticsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkManagerImpl m1050get() {
        return newInstance((DeepLinkConfig) this.deepLinkConfigProvider.get(), (BrazeNewRelicAnalytics) this.brazeNewRelicAnalyticsProvider.get());
    }

    public static DeepLinkManagerImpl_Factory create(Provider<DeepLinkConfig> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        return new DeepLinkManagerImpl_Factory(provider, provider2);
    }

    public static DeepLinkManagerImpl newInstance(DeepLinkConfig deepLinkConfig, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        return new DeepLinkManagerImpl(deepLinkConfig, brazeNewRelicAnalytics);
    }
}
