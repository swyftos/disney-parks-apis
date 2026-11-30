package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideResortManagerFactory implements e<ResortManager> {
    private final ResortCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortManagerImpl> resortManagerImplProvider;

    private ResortCheckInModule_ProvideResortManagerFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<ResortManagerImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.resortManagerImplProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideResortManagerFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<ResortManagerImpl> jVar2) {
        return new ResortCheckInModule_ProvideResortManagerFactory(resortCheckInModule, jVar, jVar2);
    }

    public static ResortManager provideResortManager(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, ResortManagerImpl resortManagerImpl) {
        return (ResortManager) i.e(resortCheckInModule.provideResortManager(proxyFactory, resortManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortManager m126get() {
        return provideResortManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortManagerImpl) this.resortManagerImplProvider.get());
    }
}
