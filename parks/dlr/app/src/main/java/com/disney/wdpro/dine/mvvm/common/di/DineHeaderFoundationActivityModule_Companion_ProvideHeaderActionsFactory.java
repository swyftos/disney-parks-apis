package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineHeaderFoundationActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<DineFoundationActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private DineHeaderFoundationActivityModule_Companion_ProvideHeaderActionsFactory(j<DineFoundationActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static DineHeaderFoundationActivityModule_Companion_ProvideHeaderActionsFactory create(j<DineFoundationActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new DineHeaderFoundationActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(DineFoundationActivity dineFoundationActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(DineHeaderFoundationActivityModule.INSTANCE.provideHeaderActions(dineFoundationActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m263get() {
        return provideHeaderActions((DineFoundationActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
