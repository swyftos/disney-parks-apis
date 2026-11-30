package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestTypeDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideSpecialRequestTypeDAFactory implements e<c<?, ?>> {
    private final ReservationDetailFragmentModule module;
    private final j<SpecialRequestTypeDA> specialRequestTypeDAProvider;

    private ReservationDetailFragmentModule_ProvideSpecialRequestTypeDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<SpecialRequestTypeDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.specialRequestTypeDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideSpecialRequestTypeDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<SpecialRequestTypeDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideSpecialRequestTypeDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideSpecialRequestTypeDA(ReservationDetailFragmentModule reservationDetailFragmentModule, SpecialRequestTypeDA specialRequestTypeDA) {
        return (c) i.e(reservationDetailFragmentModule.provideSpecialRequestTypeDA(specialRequestTypeDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m427get() {
        return provideSpecialRequestTypeDA(this.module, (SpecialRequestTypeDA) this.specialRequestTypeDAProvider.get());
    }
}
