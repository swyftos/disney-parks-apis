package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideCakeBannerDAFactory implements e<c<?, ?>> {
    private final j<CakeBannerDA> cakeBannerDAProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideCakeBannerDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CakeBannerDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.cakeBannerDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideCakeBannerDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<CakeBannerDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideCakeBannerDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideCakeBannerDA(ReservationDetailFragmentModule reservationDetailFragmentModule, CakeBannerDA cakeBannerDA) {
        return (c) i.e(reservationDetailFragmentModule.provideCakeBannerDA(cakeBannerDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m407get() {
        return provideCakeBannerDA(this.module, (CakeBannerDA) this.cakeBannerDAProvider.get());
    }
}
