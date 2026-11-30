package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailVistaLoaderViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideLoaderDAFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<ReservationDetailVistaLoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideLoaderDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<ReservationDetailVistaLoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideLoaderDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<ReservationDetailVistaLoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        return new ReservationDetailFragmentModule_ProvideLoaderDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideLoaderDA(ReservationDetailFragmentModule reservationDetailFragmentModule, WiredDelegateAdapter<ReservationDetailVistaLoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> wiredDelegateAdapter) {
        return (c) i.e(reservationDetailFragmentModule.provideLoaderDA(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m493get() {
        return provideLoaderDA(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
