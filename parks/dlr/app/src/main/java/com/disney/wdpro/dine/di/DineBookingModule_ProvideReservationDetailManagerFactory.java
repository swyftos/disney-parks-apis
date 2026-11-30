package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideReservationDetailManagerFactory implements e<ReservationDetailManager> {
    private final j<ReservationDetailManagerImpl> implProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvideReservationDetailManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<ReservationDetailManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static DineBookingModule_ProvideReservationDetailManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<ReservationDetailManagerImpl> jVar2) {
        return new DineBookingModule_ProvideReservationDetailManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static ReservationDetailManager provideReservationDetailManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, ReservationDetailManagerImpl reservationDetailManagerImpl) {
        return (ReservationDetailManager) i.e(dineBookingModule.provideReservationDetailManager(proxyFactory, reservationDetailManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailManager m83get() {
        return provideReservationDetailManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ReservationDetailManagerImpl) this.implProvider.get());
    }
}
