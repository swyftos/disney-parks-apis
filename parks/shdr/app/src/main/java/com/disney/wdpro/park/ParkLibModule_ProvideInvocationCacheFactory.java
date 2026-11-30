package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideInvocationCacheFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvideInvocationCacheFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvideInvocationCacheFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvideInvocationCacheFactory(parkLibModule);
    }

    public static InvocationCache provideInstance(ParkLibModule parkLibModule) {
        return proxyProvideInvocationCache(parkLibModule);
    }

    public static InvocationCache proxyProvideInvocationCache(ParkLibModule parkLibModule) {
        return (InvocationCache) Preconditions.checkNotNull(parkLibModule.provideInvocationCache(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public InvocationCache get() {
        return provideInstance(this.module);
    }
}
