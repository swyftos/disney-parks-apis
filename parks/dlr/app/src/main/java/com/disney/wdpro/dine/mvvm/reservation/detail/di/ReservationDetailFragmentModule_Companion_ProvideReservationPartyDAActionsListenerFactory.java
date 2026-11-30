package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailViewModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_Companion_ProvideReservationPartyDAActionsListenerFactory implements e<ReservationPartyDA.ActionsListener> {
    private final j<k<ReservationDetailViewModel>> factoryProvider;
    private final j<ReservationDetailFragment> fragmentProvider;

    private ReservationDetailFragmentModule_Companion_ProvideReservationPartyDAActionsListenerFactory(j<ReservationDetailFragment> jVar, j<k<ReservationDetailViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ReservationDetailFragmentModule_Companion_ProvideReservationPartyDAActionsListenerFactory create(j<ReservationDetailFragment> jVar, j<k<ReservationDetailViewModel>> jVar2) {
        return new ReservationDetailFragmentModule_Companion_ProvideReservationPartyDAActionsListenerFactory(jVar, jVar2);
    }

    public static ReservationPartyDA.ActionsListener provideReservationPartyDAActionsListener(ReservationDetailFragment reservationDetailFragment, k<ReservationDetailViewModel> kVar) {
        return (ReservationPartyDA.ActionsListener) i.e(ReservationDetailFragmentModule.INSTANCE.provideReservationPartyDAActionsListener(reservationDetailFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationPartyDA.ActionsListener m400get() {
        return provideReservationPartyDAActionsListener((ReservationDetailFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
