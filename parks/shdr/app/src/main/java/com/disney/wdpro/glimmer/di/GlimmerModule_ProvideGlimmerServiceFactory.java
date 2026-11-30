package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.glimmer.service.GlimmerServiceImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerModule_ProvideGlimmerServiceFactory implements Factory {
    private final Provider<GlimmerServiceImpl> glimmerServiceProvider;
    private final GlimmerModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public GlimmerModule_ProvideGlimmerServiceFactory(GlimmerModule glimmerModule, Provider provider, Provider provider2) {
        this.module = glimmerModule;
        this.proxyFactoryProvider = provider;
        this.glimmerServiceProvider = provider2;
    }

    public static GlimmerModule_ProvideGlimmerServiceFactory create(GlimmerModule glimmerModule, Provider provider, Provider provider2) {
        return new GlimmerModule_ProvideGlimmerServiceFactory(glimmerModule, provider, provider2);
    }

    public static GlimmerService provideInstance(GlimmerModule glimmerModule, Provider provider, Provider provider2) {
        return proxyProvideGlimmerService(glimmerModule, (ProxyFactory) provider.get(), (GlimmerServiceImpl) provider2.get());
    }

    public static GlimmerService proxyProvideGlimmerService(GlimmerModule glimmerModule, ProxyFactory proxyFactory, GlimmerServiceImpl glimmerServiceImpl) {
        return (GlimmerService) Preconditions.checkNotNull(glimmerModule.provideGlimmerService(proxyFactory, glimmerServiceImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public GlimmerService get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.glimmerServiceProvider);
    }
}
