package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_ProvideAddOnSummaryFooterViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryFooterAccessibilityViewBinder> accessibilityDAProvider;
    private final j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> addOnSummaryFooterViewBinderProvider;
    private final ReservationDetailFragmentModule module;

    private ReservationDetailFragmentModule_ProvideAddOnSummaryFooterViewBinderFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        this.module = reservationDetailFragmentModule;
        this.addOnSummaryFooterViewBinderProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_ProvideAddOnSummaryFooterViewBinderFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        return new ReservationDetailFragmentModule_ProvideAddOnSummaryFooterViewBinderFactory(reservationDetailFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryFooterViewBinder(ReservationDetailFragmentModule reservationDetailFragmentModule, WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model> wiredDelegateAdapter, AddOnSummaryFooterAccessibilityViewBinder addOnSummaryFooterAccessibilityViewBinder) {
        return (c) i.e(reservationDetailFragmentModule.provideAddOnSummaryFooterViewBinder(wiredDelegateAdapter, addOnSummaryFooterAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m477get() {
        return provideAddOnSummaryFooterViewBinder(this.module, (WiredDelegateAdapter) this.addOnSummaryFooterViewBinderProvider.get(), (AddOnSummaryFooterAccessibilityViewBinder) this.accessibilityDAProvider.get());
    }
}
