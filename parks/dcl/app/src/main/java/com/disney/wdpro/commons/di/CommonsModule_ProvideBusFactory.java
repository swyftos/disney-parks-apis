package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
