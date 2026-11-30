package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.dispatchers;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeDispatchersModule_ProvideMADispatchersFactory implements Factory<MADispatchers> {
    private final HawkeyeDispatchersModule module;

    private HawkeyeDispatchersModule_ProvideMADispatchersFactory(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        this.module = hawkeyeDispatchersModule;
    }

    @Override // javax.inject.Provider
    public MADispatchers get() {
        return provideMADispatchers(this.module);
    }

    public static HawkeyeDispatchersModule_ProvideMADispatchersFactory create(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        return new HawkeyeDispatchersModule_ProvideMADispatchersFactory(hawkeyeDispatchersModule);
    }

    public static MADispatchers provideMADispatchers(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        return (MADispatchers) Preconditions.checkNotNullFromProvides(hawkeyeDispatchersModule.provideMADispatchers());
    }
}
