package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideInvocationCacheFactory implements Factory<InvocationCache> {
    @Override // javax.inject.Provider
    public InvocationCache get() {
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
