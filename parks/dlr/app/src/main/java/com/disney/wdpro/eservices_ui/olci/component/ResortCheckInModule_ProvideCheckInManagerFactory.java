package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCheckInManagerFactory implements e<CheckInManager> {
    private final j<CheckInManagerImpl> checkInManagerImplProvider;
    private final ResortCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortCheckInModule_ProvideCheckInManagerFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<CheckInManagerImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.checkInManagerImplProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideCheckInManagerFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<CheckInManagerImpl> jVar2) {
        return new ResortCheckInModule_ProvideCheckInManagerFactory(resortCheckInModule, jVar, jVar2);
    }

    public static CheckInManager provideCheckInManager(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, CheckInManagerImpl checkInManagerImpl) {
        return (CheckInManager) i.e(resortCheckInModule.provideCheckInManager(proxyFactory, checkInManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInManager m104get() {
        return provideCheckInManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CheckInManagerImpl) this.checkInManagerImplProvider.get());
    }
}
