package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<DineStackActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private DineHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory(j<DineStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static DineHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory create(j<DineStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new DineHeaderStackActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(DineStackActivity dineStackActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(DineHeaderStackActivityModule.INSTANCE.provideHeaderActions(dineStackActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m264get() {
        return provideHeaderActions((DineStackActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
