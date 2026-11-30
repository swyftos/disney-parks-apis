package com.disney.wdpro.magicble.di;

import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleLocalStorageManagerFactory implements e<MbleLocalStorageManager> {
    private final j<MbleLocalStorageManagerImpl> implProvider;
    private final MbleModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MbleModule_ProvideMbleLocalStorageManagerFactory(MbleModule mbleModule, j<ProxyFactory> jVar, j<MbleLocalStorageManagerImpl> jVar2) {
        this.module = mbleModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static MbleModule_ProvideMbleLocalStorageManagerFactory create(MbleModule mbleModule, j<ProxyFactory> jVar, j<MbleLocalStorageManagerImpl> jVar2) {
        return new MbleModule_ProvideMbleLocalStorageManagerFactory(mbleModule, jVar, jVar2);
    }

    public static MbleLocalStorageManager provideMbleLocalStorageManager(MbleModule mbleModule, ProxyFactory proxyFactory, MbleLocalStorageManagerImpl mbleLocalStorageManagerImpl) {
        return (MbleLocalStorageManager) i.e(mbleModule.provideMbleLocalStorageManager(proxyFactory, mbleLocalStorageManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleLocalStorageManager m27get() {
        return provideMbleLocalStorageManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MbleLocalStorageManagerImpl) this.implProvider.get());
    }
}
