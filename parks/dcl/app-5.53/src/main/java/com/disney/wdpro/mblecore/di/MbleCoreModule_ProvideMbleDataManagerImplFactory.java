package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvideMbleDataManagerImplFactory implements Factory<MbleDataManager> {
    private final Provider<MbleDataManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvideMbleDataManagerImplFactory(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleDataManagerImpl> implProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleDataManager m9801get() {
        return provideMbleDataManagerImpl(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleDataManagerImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvideMbleDataManagerImplFactory create(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleDataManagerImpl> implProvider) {
        return new MbleCoreModule_ProvideMbleDataManagerImplFactory(module, proxyFactoryProvider, implProvider);
    }

    public static MbleDataManager provideMbleDataManagerImpl(MbleCoreModule instance, ProxyFactory proxyFactory, MbleDataManagerImpl impl) {
        return (MbleDataManager) Preconditions.checkNotNullFromProvides(instance.provideMbleDataManagerImpl(proxyFactory, impl));
    }
}
