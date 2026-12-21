package com.go.disney.disneycruise.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideInvocationCacheFactory implements Factory<InvocationCache> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideInvocationCacheFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCache m1106get() {
        return provideInvocationCache(this.module);
    }

    public static DclPaymentsModule_ProvideInvocationCacheFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideInvocationCacheFactory(dclPaymentsModule);
    }

    public static InvocationCache provideInvocationCache(DclPaymentsModule dclPaymentsModule) {
        return (InvocationCache) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideInvocationCache());
    }
}
