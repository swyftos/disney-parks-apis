package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDiningReservationManagerFactory implements tk0.e<DiningReservationManager> {
    private final j<DiningReservationManagerImpl> implProvider;
    private final DineCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineCheckInModule_ProvideDiningReservationManagerFactory(DineCheckInModule dineCheckInModule, j<ProxyFactory> jVar, j<DiningReservationManagerImpl> jVar2) {
        this.module = dineCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static DineCheckInModule_ProvideDiningReservationManagerFactory create(DineCheckInModule dineCheckInModule, j<ProxyFactory> jVar, j<DiningReservationManagerImpl> jVar2) {
        return new DineCheckInModule_ProvideDiningReservationManagerFactory(dineCheckInModule, jVar, jVar2);
    }

    public static DiningReservationManager provideDiningReservationManager(DineCheckInModule dineCheckInModule, ProxyFactory proxyFactory, DiningReservationManagerImpl diningReservationManagerImpl) {
        return (DiningReservationManager) i.e(dineCheckInModule.provideDiningReservationManager(proxyFactory, diningReservationManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningReservationManager m108get() {
        return provideDiningReservationManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DiningReservationManagerImpl) this.implProvider.get());
    }
}
