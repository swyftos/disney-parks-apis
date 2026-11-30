package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAddOnDetailsAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAddOnDetailsViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnClickableSpanViewBinderFactory implements e<c<?, ?>> {
    private final j<ReservationDetailAddOnDetailsAccessibilityViewBinder> accessibilityDelegateAdapterProvider;
    private final ReservationDetailFragmentModule module;
    private final j<WiredDelegateAdapter<ReservationDetailAddOnDetailsViewBinder, ReservationDetailAddOnDetailsViewBinder.Model>> viewBinderProvider;

    private ReservationDetailFragmentModule_ProvideAddOnClickableSpanViewBinderFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<ReservationDetailAddOnDetailsViewBinder, ReservationDetailAddOnDetailsViewBinder.Model>> jVar, j<ReservationDetailAddOnDetailsAccessibilityViewBinder> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.viewBinderProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnClickableSpanViewBinderFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<ReservationDetailAddOnDetailsViewBinder, ReservationDetailAddOnDetailsViewBinder.Model>> jVar, j<ReservationDetailAddOnDetailsAccessibilityViewBinder> jVar2) {
        return new ReservationDetailFragmentModule_ProvideAddOnClickableSpanViewBinderFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnClickableSpanViewBinder(ReservationDetailFragmentModule reservationDetailFragmentModule, WiredDelegateAdapter<ReservationDetailAddOnDetailsViewBinder, ReservationDetailAddOnDetailsViewBinder.Model> wiredDelegateAdapter, ReservationDetailAddOnDetailsAccessibilityViewBinder reservationDetailAddOnDetailsAccessibilityViewBinder) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnClickableSpanViewBinder(wiredDelegateAdapter, reservationDetailAddOnDetailsAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m401get() {
        return provideAddOnClickableSpanViewBinder(this.module, (WiredDelegateAdapter) this.viewBinderProvider.get(), (ReservationDetailAddOnDetailsAccessibilityViewBinder) this.accessibilityDelegateAdapterProvider.get());
    }
}
