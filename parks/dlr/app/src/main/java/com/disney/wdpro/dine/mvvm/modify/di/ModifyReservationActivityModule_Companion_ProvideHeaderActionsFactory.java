package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<ModifyReservationFlowActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private ModifyReservationActivityModule_Companion_ProvideHeaderActionsFactory(j<ModifyReservationFlowActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyReservationActivityModule_Companion_ProvideHeaderActionsFactory create(j<ModifyReservationFlowActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new ModifyReservationActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(ModifyReservationFlowActivity modifyReservationFlowActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(ModifyReservationActivityModule.INSTANCE.provideHeaderActions(modifyReservationFlowActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m319get() {
        return provideHeaderActions((ModifyReservationFlowActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
