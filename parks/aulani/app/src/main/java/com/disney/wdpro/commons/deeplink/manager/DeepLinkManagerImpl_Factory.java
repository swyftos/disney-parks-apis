package com.disney.wdpro.commons.deeplink.manager;

import com.disney.wdpro.commons.deeplink.DeepLinkConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DeepLinkManagerImpl_Factory implements Factory<DeepLinkManagerImpl> {
    private final Provider<DeepLinkConfig> deepLinkConfigProvider;

    public DeepLinkManagerImpl_Factory(Provider<DeepLinkConfig> provider) {
        this.deepLinkConfigProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkManagerImpl m430get() {
        return provideInstance(this.deepLinkConfigProvider);
    }

    public static DeepLinkManagerImpl provideInstance(Provider<DeepLinkConfig> provider) {
        return new DeepLinkManagerImpl((DeepLinkConfig) provider.get());
    }

    public static DeepLinkManagerImpl_Factory create(Provider<DeepLinkConfig> provider) {
        return new DeepLinkManagerImpl_Factory(provider);
    }

    public static DeepLinkManagerImpl newDeepLinkManagerImpl(DeepLinkConfig deepLinkConfig) {
        return new DeepLinkManagerImpl(deepLinkConfig);
    }
}
