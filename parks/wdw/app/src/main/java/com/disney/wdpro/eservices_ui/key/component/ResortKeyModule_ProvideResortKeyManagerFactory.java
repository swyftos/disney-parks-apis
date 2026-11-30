package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyModule_ProvideResortKeyManagerFactory implements e<ResortKeyManager> {
    private final ResortKeyModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortKeyManagerImpl> resortKeyManagerProvider;

    private ResortKeyModule_ProvideResortKeyManagerFactory(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<ResortKeyManagerImpl> jVar2) {
        this.module = resortKeyModule;
        this.proxyFactoryProvider = jVar;
        this.resortKeyManagerProvider = jVar2;
    }

    public static ResortKeyModule_ProvideResortKeyManagerFactory create(ResortKeyModule resortKeyModule, j<ProxyFactory> jVar, j<ResortKeyManagerImpl> jVar2) {
        return new ResortKeyModule_ProvideResortKeyManagerFactory(resortKeyModule, jVar, jVar2);
    }

    public static ResortKeyManager provideResortKeyManager(ResortKeyModule resortKeyModule, ProxyFactory proxyFactory, ResortKeyManagerImpl resortKeyManagerImpl) {
        return (ResortKeyManager) i.e(resortKeyModule.provideResortKeyManager(proxyFactory, resortKeyManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyManager m66get() {
        return provideResortKeyManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortKeyManagerImpl) this.resortKeyManagerProvider.get());
    }
}
