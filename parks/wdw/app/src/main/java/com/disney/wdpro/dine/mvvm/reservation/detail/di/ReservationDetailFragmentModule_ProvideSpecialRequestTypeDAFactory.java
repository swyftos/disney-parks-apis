package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestTypeDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m502get() {
        return provideSpecialRequestTypeDA(this.module, (SpecialRequestTypeDA) this.specialRequestTypeDAProvider.get());
    }
}
