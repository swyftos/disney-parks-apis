package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GuestMessageViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideGuestMessageViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<GuestMessageViewBinder, GuestMessageViewBinder.Model>> delegateAdapterProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideGuestMessageViewBinderFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<GuestMessageViewBinder, GuestMessageViewBinder.Model>> jVar) {
        this.module = reservationDetailFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideGuestMessageViewBinderFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<GuestMessageViewBinder, GuestMessageViewBinder.Model>> jVar) {
        return new ReservationDetailFragmentModule_ProvideGuestMessageViewBinderFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideGuestMessageViewBinder(ReservationDetailFragmentModule reservationDetailFragmentModule, WiredDelegateAdapter<GuestMessageViewBinder, GuestMessageViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(reservationDetailFragmentModule.provideGuestMessageViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m490get() {
        return provideGuestMessageViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
