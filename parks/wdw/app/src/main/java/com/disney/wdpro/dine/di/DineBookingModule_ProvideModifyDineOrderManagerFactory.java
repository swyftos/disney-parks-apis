package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideModifyDineOrderManagerFactory implements e<ModifyReservationManager> {
    private final j<ModifyReservationManagerImpl> implProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvideModifyDineOrderManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<ModifyReservationManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static DineBookingModule_ProvideModifyDineOrderManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<ModifyReservationManagerImpl> jVar2) {
        return new DineBookingModule_ProvideModifyDineOrderManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static ModifyReservationManager provideModifyDineOrderManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, ModifyReservationManagerImpl modifyReservationManagerImpl) {
        return (ModifyReservationManager) i.e(dineBookingModule.provideModifyDineOrderManager(proxyFactory, modifyReservationManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationManager m118get() {
        return provideModifyDineOrderManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ModifyReservationManagerImpl) this.implProvider.get());
    }
}
