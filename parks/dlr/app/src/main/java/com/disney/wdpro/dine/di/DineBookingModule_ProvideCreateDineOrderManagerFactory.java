package com.disney.wdpro.dine.di;

import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideCreateDineOrderManagerFactory implements e<BookingReservationManager> {
    private final j<BookingReservationManagerImpl> implProvider;
    private final DineBookingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private DineBookingModule_ProvideCreateDineOrderManagerFactory(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<BookingReservationManagerImpl> jVar2) {
        this.module = dineBookingModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static DineBookingModule_ProvideCreateDineOrderManagerFactory create(DineBookingModule dineBookingModule, j<ProxyFactory> jVar, j<BookingReservationManagerImpl> jVar2) {
        return new DineBookingModule_ProvideCreateDineOrderManagerFactory(dineBookingModule, jVar, jVar2);
    }

    public static BookingReservationManager provideCreateDineOrderManager(DineBookingModule dineBookingModule, ProxyFactory proxyFactory, BookingReservationManagerImpl bookingReservationManagerImpl) {
        return (BookingReservationManager) i.e(dineBookingModule.provideCreateDineOrderManager(proxyFactory, bookingReservationManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingReservationManager m74get() {
        return provideCreateDineOrderManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (BookingReservationManagerImpl) this.implProvider.get());
    }
}
