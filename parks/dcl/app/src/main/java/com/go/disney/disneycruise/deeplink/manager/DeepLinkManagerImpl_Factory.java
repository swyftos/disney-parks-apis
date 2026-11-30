package com.go.disney.disneycruise.deeplink.manager;

import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeepLinkManagerImpl_Factory implements Factory<DeepLinkManagerImpl> {
    private final Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
    private final Provider<DeepLinkConfig> deepLinkConfigProvider;

    private DeepLinkManagerImpl_Factory(Provider<DeepLinkConfig> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        this.deepLinkConfigProvider = provider;
        this.brazeNewRelicAnalyticsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DeepLinkManagerImpl get() {
        return newInstance(this.deepLinkConfigProvider.get(), this.brazeNewRelicAnalyticsProvider.get());
    }

    public static DeepLinkManagerImpl_Factory create(Provider<DeepLinkConfig> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        return new DeepLinkManagerImpl_Factory(provider, provider2);
    }

    public static DeepLinkManagerImpl newInstance(DeepLinkConfig deepLinkConfig, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        return new DeepLinkManagerImpl(deepLinkConfig, brazeNewRelicAnalytics);
    }
}
