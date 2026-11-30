package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.MbleTokenManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory implements e<MbleTokenManager> {
    private final j<MbleTokenManagerImpl> implProvider;
    private final MbleCoreModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleTokenManagerImpl> jVar2) {
        this.module = mbleCoreModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule mbleCoreModule, j<ProxyFactory> jVar, j<MbleTokenManagerImpl> jVar2) {
        return new MbleCoreModule_ProvidesMbleTokenManager$magic_ble_core_lib_releaseFactory(mbleCoreModule, jVar, jVar2);
    }

    public static MbleTokenManager providesMbleTokenManager$magic_ble_core_lib_release(MbleCoreModule mbleCoreModule, ProxyFactory proxyFactory, MbleTokenManagerImpl mbleTokenManagerImpl) {
        return (MbleTokenManager) i.e(mbleCoreModule.providesMbleTokenManager$magic_ble_core_lib_release(proxyFactory, mbleTokenManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleTokenManager m60get() {
        return providesMbleTokenManager$magic_ble_core_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleTokenManagerImpl) this.implProvider.get());
    }
}
