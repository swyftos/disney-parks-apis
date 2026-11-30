package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineBookingManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvidesDineBookingManagerFactory implements e<DineBookingManager> {
    private final j<DineBookingManagerImpl> implProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvidesDineBookingManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineBookingManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static DineBookingModule_ProvidesDineBookingManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineBookingManagerImpl> jVar2) {
        return new DineBookingModule_ProvidesDineBookingManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static DineBookingManager providesDineBookingManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, DineBookingManagerImpl dineBookingManagerImpl) {
        return (DineBookingManager) i.e(dineBookingModule.providesDineBookingManager(proxyFactory, dineBookingManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineBookingManager m86get() {
        return providesDineBookingManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DineBookingManagerImpl) this.implProvider.get());
    }
}
