package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideBusFactory implements Factory<Bus> {
    private static final CommonsModule_ProvideBusFactory INSTANCE = new CommonsModule_ProvideBusFactory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Bus m432get() {
        return provideInstance();
    }

    public static Bus provideInstance() {
        return proxyProvideBus();
    }

    public static CommonsModule_ProvideBusFactory create() {
        return INSTANCE;
    }

    public static Bus proxyProvideBus() {
        return (Bus) Preconditions.checkNotNull(CommonsModule.provideBus(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
