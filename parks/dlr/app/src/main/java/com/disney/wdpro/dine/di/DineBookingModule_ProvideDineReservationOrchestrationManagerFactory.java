package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManager;
import com.disney.wdpro.dine.service.manager.DineReservationOrchestrationManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideDineReservationOrchestrationManagerFactory implements e<DineReservationOrchestrationManager> {
    private final j<DineReservationOrchestrationManagerImpl> dineReservationOrchestrationManagerImplProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvideDineReservationOrchestrationManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineReservationOrchestrationManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.dineReservationOrchestrationManagerImplProvider = jVar2;
    }

    public static DineBookingModule_ProvideDineReservationOrchestrationManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<DineReservationOrchestrationManagerImpl> jVar2) {
        return new DineBookingModule_ProvideDineReservationOrchestrationManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static DineReservationOrchestrationManager provideDineReservationOrchestrationManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, DineReservationOrchestrationManagerImpl dineReservationOrchestrationManagerImpl) {
        return (DineReservationOrchestrationManager) i.e(dineBookingModule.provideDineReservationOrchestrationManager(proxyFactory, dineReservationOrchestrationManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationOrchestrationManager m77get() {
        return provideDineReservationOrchestrationManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DineReservationOrchestrationManagerImpl) this.dineReservationOrchestrationManagerImplProvider.get());
    }
}
