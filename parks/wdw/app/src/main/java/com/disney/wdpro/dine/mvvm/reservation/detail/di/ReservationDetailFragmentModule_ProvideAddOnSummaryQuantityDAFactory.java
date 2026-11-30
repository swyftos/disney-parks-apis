package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnSummaryQuantityDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductQuantityDA> addOnSummaryProductQuantityDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideAddOnSummaryQuantityDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductQuantityDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.addOnSummaryProductQuantityDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnSummaryQuantityDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<AddOnSummaryProductQuantityDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideAddOnSummaryQuantityDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideAddOnSummaryQuantityDA(ReservationDetailFragmentModule reservationDetailFragmentModule, AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnSummaryQuantityDA(addOnSummaryProductQuantityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m481get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
