package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAdapter;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideReservationDetailAdapterFactory implements e<ReservationDetailAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideReservationDetailAdapterFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = reservationDetailFragmentModule;
        this.mapProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideReservationDetailAdapterFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new ReservationDetailFragmentModule_ProvideReservationDetailAdapterFactory(reservationDetailFragmentModule, jVar);
    }

    public static ReservationDetailAdapter provideReservationDetailAdapter(ReservationDetailFragmentModule reservationDetailFragmentModule, Map<Integer, c<?, ?>> map) {
        return (ReservationDetailAdapter) i.e(reservationDetailFragmentModule.provideReservationDetailAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailAdapter m497get() {
        return provideReservationDetailAdapter(this.module, (Map) this.mapProvider.get());
    }
}
