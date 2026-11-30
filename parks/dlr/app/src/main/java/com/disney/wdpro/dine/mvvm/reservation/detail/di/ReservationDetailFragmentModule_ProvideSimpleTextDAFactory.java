package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideSimpleTextDAFactory implements e<c<?, ?>> {
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideSimpleTextDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule) {
        this.module = reservationDetailFragmentModule;
    }

    public static ReservationDetailFragmentModule_ProvideSimpleTextDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule) {
        return new ReservationDetailFragmentModule_ProvideSimpleTextDAFactory(reservationDetailFragmentModule);
    }

    public static c<?, ?> provideSimpleTextDA(ReservationDetailFragmentModule reservationDetailFragmentModule) {
        return (c) i.e(reservationDetailFragmentModule.provideSimpleTextDA());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m426get() {
        return provideSimpleTextDA(this.module);
    }
}
