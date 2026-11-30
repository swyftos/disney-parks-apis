package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReservationActionsDAFactory implements e<c<?, ?>> {
    private final j<ReservationActionsAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<ReservationActionsDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideReservationActionsDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationActionsDA> jVar, j<ReservationActionsAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideReservationActionsDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationActionsDA> jVar, j<ReservationActionsAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideReservationActionsDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideReservationActionsDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationActionsDA reservationActionsDA, ReservationActionsAccessibilityDA reservationActionsAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideReservationActionsDA(reservationActionsDA, reservationActionsAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m420get() {
        return provideReservationActionsDA(this.module, (ReservationActionsDA) this.delegateAdapterProvider.get(), (ReservationActionsAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
