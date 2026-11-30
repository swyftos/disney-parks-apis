package com.disney.wdpro.reservation_mods.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManager;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class ReservationModsModule_ProvideCancelReservationManager$reservation_mods_releaseFactory implements e<CancelReservationManager> {
    private final j<CancelReservationManagerImpl> cancelReservationManagerImplProvider;
    private final ReservationModsModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ReservationModsModule_ProvideCancelReservationManager$reservation_mods_releaseFactory(ReservationModsModule reservationModsModule, j<ProxyFactory> jVar, j<CancelReservationManagerImpl> jVar2) {
        this.module = reservationModsModule;
        this.proxyFactoryProvider = jVar;
        this.cancelReservationManagerImplProvider = jVar2;
    }

    public static ReservationModsModule_ProvideCancelReservationManager$reservation_mods_releaseFactory create(ReservationModsModule reservationModsModule, j<ProxyFactory> jVar, j<CancelReservationManagerImpl> jVar2) {
        return new ReservationModsModule_ProvideCancelReservationManager$reservation_mods_releaseFactory(reservationModsModule, jVar, jVar2);
    }

    public static CancelReservationManager provideCancelReservationManager$reservation_mods_release(ReservationModsModule reservationModsModule, ProxyFactory proxyFactory, CancelReservationManagerImpl cancelReservationManagerImpl) {
        return (CancelReservationManager) i.e(reservationModsModule.provideCancelReservationManager$reservation_mods_release(proxyFactory, cancelReservationManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationManager m100get() {
        return provideCancelReservationManager$reservation_mods_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CancelReservationManagerImpl) this.cancelReservationManagerImplProvider.get());
    }
}
