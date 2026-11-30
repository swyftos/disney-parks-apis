package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class KeyCommonsModule_ProvideInvocationCacheFactory implements Factory<InvocationCache> {
    private final KeyCommonsModule module;

    public KeyCommonsModule_ProvideInvocationCacheFactory(KeyCommonsModule keyCommonsModule) {
        this.module = keyCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCache m483get() {
        return provideInstance(this.module);
    }

    public static InvocationCache provideInstance(KeyCommonsModule keyCommonsModule) {
        return proxyProvideInvocationCache(keyCommonsModule);
    }

    public static KeyCommonsModule_ProvideInvocationCacheFactory create(KeyCommonsModule keyCommonsModule) {
        return new KeyCommonsModule_ProvideInvocationCacheFactory(keyCommonsModule);
    }

    public static InvocationCache proxyProvideInvocationCache(KeyCommonsModule keyCommonsModule) {
        return (InvocationCache) Preconditions.checkNotNull(keyCommonsModule.provideInvocationCache(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
