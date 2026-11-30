package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory implements e<MbleAdvertisingManager> {
    private final j<MbleAdvertisingManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleAdvertisingManagerImpl> jVar2) {
        this.module = mbleCoreModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleAdvertisingManagerImpl> jVar2) {
        return new MbleCoreModule_ProvidesMbleAdvertisingManager$magic_ble_core_lib_releaseFactory(mbleCoreModule, jVar, jVar2);
    }

    public static MbleAdvertisingManager providesMbleAdvertisingManager$magic_ble_core_lib_release(MbleCoreModule mbleCoreModule, ProxyFactory proxyFactory, MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl) {
        return (MbleAdvertisingManager) i.e(mbleCoreModule.providesMbleAdvertisingManager$magic_ble_core_lib_release(proxyFactory, mbleAdvertisingManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleAdvertisingManager m57get() {
        return providesMbleAdvertisingManager$magic_ble_core_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleAdvertisingManagerImpl) this.implProvider.get());
    }
}
