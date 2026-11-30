package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideHorizontalGrayLineDAFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideHorizontalGrayLineDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<HorizontalGrayLineDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideHorizontalGrayLineDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<HorizontalGrayLineDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideHorizontalGrayLineDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideHorizontalGrayLineDA(ReservationDetailFragmentModule reservationDetailFragmentModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(reservationDetailFragmentModule.provideHorizontalGrayLineDA(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m492get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
