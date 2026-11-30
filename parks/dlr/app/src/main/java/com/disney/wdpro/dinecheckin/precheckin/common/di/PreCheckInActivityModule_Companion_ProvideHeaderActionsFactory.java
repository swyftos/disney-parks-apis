package com.disney.wdpro.dinecheckin.precheckin.common.di;

import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<DinePreCheckInActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private PreCheckInActivityModule_Companion_ProvideHeaderActionsFactory(j<DinePreCheckInActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static PreCheckInActivityModule_Companion_ProvideHeaderActionsFactory create(j<DinePreCheckInActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new PreCheckInActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(DinePreCheckInActivity dinePreCheckInActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(PreCheckInActivityModule.INSTANCE.provideHeaderActions(dinePreCheckInActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m153get() {
        return provideHeaderActions((DinePreCheckInActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
