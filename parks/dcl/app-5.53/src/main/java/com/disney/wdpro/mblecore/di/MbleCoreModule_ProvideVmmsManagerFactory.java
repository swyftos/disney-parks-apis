package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.api.VmmsManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvideVmmsManagerFactory implements Factory<VmmsManager> {
    private final Provider<VmmsManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvideVmmsManagerFactory(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<VmmsManagerImpl> implProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsManager m9806get() {
        return provideVmmsManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VmmsManagerImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvideVmmsManagerFactory create(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<VmmsManagerImpl> implProvider) {
        return new MbleCoreModule_ProvideVmmsManagerFactory(module, proxyFactoryProvider, implProvider);
    }

    public static VmmsManager provideVmmsManager(MbleCoreModule instance, ProxyFactory proxyFactory, VmmsManagerImpl impl) {
        return (VmmsManager) Preconditions.checkNotNullFromProvides(instance.provideVmmsManager(proxyFactory, impl));
    }
}
