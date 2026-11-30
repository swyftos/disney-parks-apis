package com.disney.wdpro.reservation_mods.di;

import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProviderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class ReservationModsModule_ProvideResortCTAFactory implements e<CancelReservationCTAProvider> {
    private final j<CancelReservationCTAProviderImpl> cancelReservationCTAProviderImplProvider;
    private final ReservationModsModule module;

    private ReservationModsModule_ProvideResortCTAFactory(ReservationModsModule reservationModsModule, j<CancelReservationCTAProviderImpl> jVar) {
        this.module = reservationModsModule;
        this.cancelReservationCTAProviderImplProvider = jVar;
    }

    public static ReservationModsModule_ProvideResortCTAFactory create(ReservationModsModule reservationModsModule, j<CancelReservationCTAProviderImpl> jVar) {
        return new ReservationModsModule_ProvideResortCTAFactory(reservationModsModule, jVar);
    }

    public static CancelReservationCTAProvider provideResortCTA(ReservationModsModule reservationModsModule, CancelReservationCTAProviderImpl cancelReservationCTAProviderImpl) {
        return (CancelReservationCTAProvider) i.e(reservationModsModule.provideResortCTA(cancelReservationCTAProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelReservationCTAProvider m101get() {
        return provideResortCTA(this.module, (CancelReservationCTAProviderImpl) this.cancelReservationCTAProviderImplProvider.get());
    }
}
