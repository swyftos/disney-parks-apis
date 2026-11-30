package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortUIManagerFactory implements e<ResortUIManager> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortUIManagerImpl> resortUIManagerImplProvider;

    private ResortDetailModule_ProvideResortUIManagerFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortUIManagerImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.resortUIManagerImplProvider = jVar2;
    }

    public static ResortDetailModule_ProvideResortUIManagerFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortUIManagerImpl> jVar2) {
        return new ResortDetailModule_ProvideResortUIManagerFactory(resortDetailModule, jVar, jVar2);
    }

    public static ResortUIManager provideResortUIManager(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, ResortUIManagerImpl resortUIManagerImpl) {
        return (ResortUIManager) i.e(resortDetailModule.provideResortUIManager(proxyFactory, resortUIManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortUIManager m307get() {
        return provideResortUIManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortUIManagerImpl) this.resortUIManagerImplProvider.get());
    }
}
