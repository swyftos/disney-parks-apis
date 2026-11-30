package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFoundationActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<ReservationDetailFoundationActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private ReservationDetailFoundationActivityModule_Companion_ProvideHeaderActionsFactory(j<ReservationDetailFoundationActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ReservationDetailFoundationActivityModule_Companion_ProvideHeaderActionsFactory create(j<ReservationDetailFoundationActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new ReservationDetailFoundationActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(ReservationDetailFoundationActivity reservationDetailFoundationActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(ReservationDetailFoundationActivityModule.INSTANCE.provideHeaderActions(reservationDetailFoundationActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m433get() {
        return provideHeaderActions((ReservationDetailFoundationActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
