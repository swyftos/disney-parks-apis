package com.disney.wdpro.digital_key_core.di;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class KeyCommonsModule_ProvideBusFactory implements Factory<Bus> {
    private final KeyCommonsModule module;

    public KeyCommonsModule_ProvideBusFactory(KeyCommonsModule keyCommonsModule) {
        this.module = keyCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Bus m482get() {
        return provideInstance(this.module);
    }

    public static Bus provideInstance(KeyCommonsModule keyCommonsModule) {
        return proxyProvideBus(keyCommonsModule);
    }

    public static KeyCommonsModule_ProvideBusFactory create(KeyCommonsModule keyCommonsModule) {
        return new KeyCommonsModule_ProvideBusFactory(keyCommonsModule);
    }

    public static Bus proxyProvideBus(KeyCommonsModule keyCommonsModule) {
        return (Bus) Preconditions.checkNotNull(keyCommonsModule.provideBus(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
