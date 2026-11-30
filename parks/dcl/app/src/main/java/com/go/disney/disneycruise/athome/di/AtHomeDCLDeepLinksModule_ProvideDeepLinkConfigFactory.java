package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory implements Factory<DeepLinkConfig> {
    private final Provider<DeepLinkNavigationProvider> defaultProvider;

    private AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory(Provider<DeepLinkNavigationProvider> defaultProvider) {
        this.defaultProvider = defaultProvider;
    }

    @Override // javax.inject.Provider
    public DeepLinkConfig get() {
        return provideDeepLinkConfig(this.defaultProvider.get());
    }

    public static AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory create(Provider<DeepLinkNavigationProvider> defaultProvider) {
        return new AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory(defaultProvider);
    }

    public static DeepLinkConfig provideDeepLinkConfig(DeepLinkNavigationProvider defaultProvider) {
        return (DeepLinkConfig) Preconditions.checkNotNullFromProvides(AtHomeDCLDeepLinksModule.provideDeepLinkConfig(defaultProvider));
    }
}
