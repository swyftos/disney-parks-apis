package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CommonsModule_ProvideBusFactory implements Factory<Bus> {
    @Override // javax.inject.Provider
    public Bus get() {
        return provideBus();
    }

    public static CommonsModule_ProvideBusFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Bus provideBus() {
        return (Bus) Preconditions.checkNotNullFromProvides(CommonsModule.provideBus());
    }

    private static final class InstanceHolder {
        private static final CommonsModule_ProvideBusFactory INSTANCE = new CommonsModule_ProvideBusFactory();

        private InstanceHolder() {
        }
    }
}
