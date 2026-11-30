package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReservationPartyDAFactory implements e<c<?, ?>> {
    private final j<ReservationPartyAccessibilityDA> accessibilityDelegateProvider;
    private final ReservationDetailFragmentModule module;
    private final j<ReservationPartyDA> reservationPartyDAProvider;

    private ReservationDetailFragmentModule_ProvideReservationPartyDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationPartyDA> jVar, j<ReservationPartyAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.reservationPartyDAProvider = jVar;
        this.accessibilityDelegateProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideReservationPartyDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationPartyDA> jVar, j<ReservationPartyAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideReservationPartyDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideReservationPartyDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationPartyDA reservationPartyDA, ReservationPartyAccessibilityDA reservationPartyAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideReservationPartyDA(reservationPartyDA, reservationPartyAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m425get() {
        return provideReservationPartyDA(this.module, (ReservationPartyDA) this.reservationPartyDAProvider.get(), (ReservationPartyAccessibilityDA) this.accessibilityDelegateProvider.get());
    }
}
