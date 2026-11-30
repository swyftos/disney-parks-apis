package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.glimmer.manager.CocosJSManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerModule_ProvideCocosJSManagerFactory implements Factory {
    private final GlimmerModule module;

    public GlimmerModule_ProvideCocosJSManagerFactory(GlimmerModule glimmerModule) {
        this.module = glimmerModule;
    }

    public static GlimmerModule_ProvideCocosJSManagerFactory create(GlimmerModule glimmerModule) {
        return new GlimmerModule_ProvideCocosJSManagerFactory(glimmerModule);
    }

    public static CocosJSManager provideInstance(GlimmerModule glimmerModule) {
        return proxyProvideCocosJSManager(glimmerModule);
    }

    public static CocosJSManager proxyProvideCocosJSManager(GlimmerModule glimmerModule) {
        return (CocosJSManager) Preconditions.checkNotNull(glimmerModule.provideCocosJSManager(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public CocosJSManager get() {
        return provideInstance(this.module);
    }
}
