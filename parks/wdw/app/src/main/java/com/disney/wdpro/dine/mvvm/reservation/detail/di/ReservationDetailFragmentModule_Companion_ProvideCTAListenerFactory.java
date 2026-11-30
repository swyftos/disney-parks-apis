package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.views.CTASection;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragmentModule_Companion_ProvideCTAListenerFactory implements e<CTASection.c> {
    private final j<k<ReservationDetailViewModel>> factoryProvider;
    private final j<ReservationDetailFragment> fragmentProvider;

    private ReservationDetailFragmentModule_Companion_ProvideCTAListenerFactory(j<ReservationDetailFragment> jVar, j<k<ReservationDetailViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_Companion_ProvideCTAListenerFactory create(j<ReservationDetailFragment> jVar, j<k<ReservationDetailViewModel>> jVar2) {
        return new ReservationDetailFragmentModule_Companion_ProvideCTAListenerFactory(jVar, jVar2);
    }

    public static CTASection.c provideCTAListener(ReservationDetailFragment reservationDetailFragment, k<ReservationDetailViewModel> kVar) {
        return (CTASection.c) i.e(ReservationDetailFragmentModule.INSTANCE.provideCTAListener(reservationDetailFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CTASection.c m469get() {
        return provideCTAListener((ReservationDetailFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
