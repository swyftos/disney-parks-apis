package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityViewModel;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_Companion_ProvideConfirmSessionProviderFactory implements e<ModifySession.ModifySessionProvider> {
    private final j<ModifyReservationFlowActivity> activityProvider;
    private final j<k<ModifyReservationActivityViewModel>> factoryProvider;

    private ModifyReservationActivityModule_Companion_ProvideConfirmSessionProviderFactory(j<ModifyReservationFlowActivity> jVar, j<k<ModifyReservationActivityViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ModifyReservationActivityModule_Companion_ProvideConfirmSessionProviderFactory create(j<ModifyReservationFlowActivity> jVar, j<k<ModifyReservationActivityViewModel>> jVar2) {
        return new ModifyReservationActivityModule_Companion_ProvideConfirmSessionProviderFactory(jVar, jVar2);
    }

    public static ModifySession.ModifySessionProvider provideConfirmSessionProvider(ModifyReservationFlowActivity modifyReservationFlowActivity, k<ModifyReservationActivityViewModel> kVar) {
        return (ModifySession.ModifySessionProvider) i.e(ModifyReservationActivityModule.INSTANCE.provideConfirmSessionProvider(modifyReservationFlowActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifySession.ModifySessionProvider m318get() {
        return provideConfirmSessionProvider((ModifyReservationFlowActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
