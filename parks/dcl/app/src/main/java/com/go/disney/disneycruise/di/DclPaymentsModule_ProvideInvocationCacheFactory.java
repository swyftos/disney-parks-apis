package com.go.disney.disneycruise.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideInvocationCacheFactory implements Factory<InvocationCache> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideInvocationCacheFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public InvocationCache get() {
        return provideInvocationCache(this.module);
    }

    public static DclPaymentsModule_ProvideInvocationCacheFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideInvocationCacheFactory(dclPaymentsModule);
    }

    public static InvocationCache provideInvocationCache(DclPaymentsModule dclPaymentsModule) {
        return (InvocationCache) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideInvocationCache());
    }
}
