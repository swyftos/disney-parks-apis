package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReservationDateDAFactory implements e<c<?, ?>> {
    private final j<ReservationDateAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<ReservationDateDA> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideReservationDateDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideReservationDateDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideReservationDateDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideReservationDateDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReservationDateDA reservationDateDA, ReservationDateAccessibilityDA reservationDateAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideReservationDateDA(reservationDateDA, reservationDateAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m421get() {
        return provideReservationDateDA(this.module, (ReservationDateDA) this.delegateAdapterProvider.get(), (ReservationDateAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
