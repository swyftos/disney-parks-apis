package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.dispatchers;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeDispatchersModule_ProvideMADispatchersFactory implements Factory<MADispatchers> {
    private final HawkeyeDispatchersModule module;

    private HawkeyeDispatchersModule_ProvideMADispatchersFactory(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        this.module = hawkeyeDispatchersModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m971get() {
        return provideMADispatchers(this.module);
    }

    public static HawkeyeDispatchersModule_ProvideMADispatchersFactory create(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        return new HawkeyeDispatchersModule_ProvideMADispatchersFactory(hawkeyeDispatchersModule);
    }

    public static MADispatchers provideMADispatchers(HawkeyeDispatchersModule hawkeyeDispatchersModule) {
        return (MADispatchers) Preconditions.checkNotNullFromProvides(hawkeyeDispatchersModule.provideMADispatchers());
    }
}
