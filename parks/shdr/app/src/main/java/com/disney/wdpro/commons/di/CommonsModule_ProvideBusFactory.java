package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CommonsModule_ProvideBusFactory implements Factory {
    private static final CommonsModule_ProvideBusFactory INSTANCE = new CommonsModule_ProvideBusFactory();

    public static CommonsModule_ProvideBusFactory create() {
        return INSTANCE;
    }

    public static Bus provideInstance() {
        return proxyProvideBus();
    }

    public static Bus proxyProvideBus() {
        return (Bus) Preconditions.checkNotNull(CommonsModule.provideBus(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public Bus get() {
        return provideInstance();
    }
}
