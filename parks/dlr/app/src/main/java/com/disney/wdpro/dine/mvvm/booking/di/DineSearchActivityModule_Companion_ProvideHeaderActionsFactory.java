package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<DineSearchActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private DineSearchActivityModule_Companion_ProvideHeaderActionsFactory(j<DineSearchActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static DineSearchActivityModule_Companion_ProvideHeaderActionsFactory create(j<DineSearchActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new DineSearchActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(DineSearchActivity dineSearchActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(DineSearchActivityModule.INSTANCE.provideHeaderActions(dineSearchActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m191get() {
        return provideHeaderActions((DineSearchActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
