package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory implements Factory<MbleAdvertisingManager> {
    private final Provider<MbleAdvertisingManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleAdvertisingManagerImpl> implProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleAdvertisingManager m9807get() {
        return providesMbleAdvertisingManager$magic_ble_core_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleAdvertisingManagerImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<MbleAdvertisingManagerImpl> implProvider) {
        return new MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory(module, proxyFactoryProvider, implProvider);
    }

    public static MbleAdvertisingManager providesMbleAdvertisingManager$magic_ble_core_lib_release(MbleCoreModule instance, ProxyFactory proxyFactory, MbleAdvertisingManagerImpl impl) {
        return (MbleAdvertisingManager) Preconditions.checkNotNullFromProvides(instance.providesMbleAdvertisingManager$magic_ble_core_lib_release(proxyFactory, impl));
    }
}
