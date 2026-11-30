package com.disney.wdpro.opp.dine.mvvm.core.di;

import jm0.e;
import jm0.i;
import oq.b;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderLocationsRepositoryModule_Companion_ProvideDispatcherProviderFactory implements e<b> {

    private static final class InstanceHolder {
        static final MobileOrderLocationsRepositoryModule_Companion_ProvideDispatcherProviderFactory INSTANCE = new MobileOrderLocationsRepositoryModule_Companion_ProvideDispatcherProviderFactory();

        private InstanceHolder() {
        }
    }

    public static MobileOrderLocationsRepositoryModule_Companion_ProvideDispatcherProviderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static b provideDispatcherProvider() {
        return (b) i.e(MobileOrderLocationsRepositoryModule.INSTANCE.provideDispatcherProvider());
    }

    public b get() {
        return provideDispatcherProvider();
    }
}
