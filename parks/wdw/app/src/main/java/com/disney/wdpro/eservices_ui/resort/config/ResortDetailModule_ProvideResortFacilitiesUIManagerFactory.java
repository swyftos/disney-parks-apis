package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortFacilitiesUIManagerFactory implements e<ResortFacilitiesUIManager> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortFacilitiesUIManagerImpl> resortFacilitiesUIManagerProvider;

    private ResortDetailModule_ProvideResortFacilitiesUIManagerFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortFacilitiesUIManagerImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.resortFacilitiesUIManagerProvider = jVar2;
    }

    public static ResortDetailModule_ProvideResortFacilitiesUIManagerFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortFacilitiesUIManagerImpl> jVar2) {
        return new ResortDetailModule_ProvideResortFacilitiesUIManagerFactory(resortDetailModule, jVar, jVar2);
    }

    public static ResortFacilitiesUIManager provideResortFacilitiesUIManager(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, ResortFacilitiesUIManagerImpl resortFacilitiesUIManagerImpl) {
        return (ResortFacilitiesUIManager) i.e(resortDetailModule.provideResortFacilitiesUIManager(proxyFactory, resortFacilitiesUIManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortFacilitiesUIManager m304get() {
        return provideResortFacilitiesUIManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortFacilitiesUIManagerImpl) this.resortFacilitiesUIManagerProvider.get());
    }
}
