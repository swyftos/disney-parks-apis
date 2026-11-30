package com.disney.wdpro.shdr.deeplink.model;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DeepLinkDelegate_Factory implements Factory {
    private final Provider<DeeplinkConfig> deeplinkConfigProvider;

    public DeepLinkDelegate_Factory(Provider<DeeplinkConfig> provider) {
        this.deeplinkConfigProvider = provider;
    }

    public static DeepLinkDelegate_Factory create(Provider<DeeplinkConfig> provider) {
        return new DeepLinkDelegate_Factory(provider);
    }

    public static DeepLinkDelegate newDeepLinkDelegate(DeeplinkConfig deeplinkConfig) {
        return new DeepLinkDelegate(deeplinkConfig);
    }

    public static DeepLinkDelegate provideInstance(Provider<DeeplinkConfig> provider) {
        return new DeepLinkDelegate(provider.get());
    }

    @Override // javax.inject.Provider
    public DeepLinkDelegate get() {
        return provideInstance(this.deeplinkConfigProvider);
    }
}
