package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailStackActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<ReservationDetailStackActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private ReservationDetailStackActivityModule_Companion_ProvideHeaderActionsFactory(j<ReservationDetailStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ReservationDetailStackActivityModule_Companion_ProvideHeaderActionsFactory create(j<ReservationDetailStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new ReservationDetailStackActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(ReservationDetailStackActivity reservationDetailStackActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(ReservationDetailStackActivityModule.INSTANCE.provideHeaderActions(reservationDetailStackActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m510get() {
        return provideHeaderActions((ReservationDetailStackActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
