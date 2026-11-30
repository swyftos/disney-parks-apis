package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationAccessibilityDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideGenericDineReservationDAFactory implements e<c<?, ?>> {
    private final j<GenericDineReservationAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<GenericDineReservationDA> genericDineReservationDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideGenericDineReservationDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<GenericDineReservationDA> jVar, j<GenericDineReservationAccessibilityDA> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.genericDineReservationDAProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideGenericDineReservationDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<GenericDineReservationDA> jVar, j<GenericDineReservationAccessibilityDA> jVar2) {
        return new ReservationDetailFragmentModule_ProvideGenericDineReservationDAFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideGenericDineReservationDA(ReservationDetailFragmentModule reservationDetailFragmentModule, GenericDineReservationDA genericDineReservationDA, GenericDineReservationAccessibilityDA genericDineReservationAccessibilityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideGenericDineReservationDA(genericDineReservationDA, genericDineReservationAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m489get() {
        return provideGenericDineReservationDA(this.module, (GenericDineReservationDA) this.genericDineReservationDAProvider.get(), (GenericDineReservationAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
