package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideInvocationCacheFactory implements Factory<InvocationCache> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCache m453get() {
        return provideInvocationCache();
    }

    public static NavigationConfigModule_ProvideInvocationCacheFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InvocationCache provideInvocationCache() {
        return (InvocationCache) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideInvocationCache());
    }

    private static final class InstanceHolder {
        static final NavigationConfigModule_ProvideInvocationCacheFactory INSTANCE = new NavigationConfigModule_ProvideInvocationCacheFactory();

        private InstanceHolder() {
        }
    }
}
