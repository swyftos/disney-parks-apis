package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.MbleTokenManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory implements Factory<MbleTokenManager> {
    private final Provider<MbleTokenManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleTokenManagerImpl> implProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleTokenManager m9810get() {
        return providesMbleTokenManager$magic_ble_core_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleTokenManagerImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleTokenManagerImpl> implProvider) {
        return new MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory(module, proxyFactoryProvider, implProvider);
    }

    public static MbleTokenManager providesMbleTokenManager$magic_ble_core_lib_release(MbleCoreModule instance, ProxyFactory proxyFactory, MbleTokenManagerImpl impl) {
        return (MbleTokenManager) Preconditions.checkNotNullFromProvides(instance.providesMbleTokenManager$magic_ble_core_lib_release(proxyFactory, impl));
    }
}
