package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory implements Factory<DeepLinkConfig> {
    private final Provider<DeepLinkNavigationProvider> defaultProvider;

    private AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory(Provider<DeepLinkNavigationProvider> defaultProvider) {
        this.defaultProvider = defaultProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkConfig m266get() {
        return provideDeepLinkConfig((DeepLinkNavigationProvider) this.defaultProvider.get());
    }

    public static AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory create(Provider<DeepLinkNavigationProvider> defaultProvider) {
        return new AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory(defaultProvider);
    }

    public static DeepLinkConfig provideDeepLinkConfig(DeepLinkNavigationProvider defaultProvider) {
        return (DeepLinkConfig) Preconditions.checkNotNullFromProvides(AtHomeDCLDeepLinksModule.provideDeepLinkConfig(defaultProvider));
    }
}
