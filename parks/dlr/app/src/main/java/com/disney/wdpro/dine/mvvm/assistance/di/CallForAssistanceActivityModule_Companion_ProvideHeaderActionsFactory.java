package com.disney.wdpro.dine.mvvm.assistance.di;

import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceStackActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CallForAssistanceActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<CallForAssistanceStackActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private CallForAssistanceActivityModule_Companion_ProvideHeaderActionsFactory(j<CallForAssistanceStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static CallForAssistanceActivityModule_Companion_ProvideHeaderActionsFactory create(j<CallForAssistanceStackActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new CallForAssistanceActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(CallForAssistanceStackActivity callForAssistanceStackActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(CallForAssistanceActivityModule.INSTANCE.provideHeaderActions(callForAssistanceStackActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m90get() {
        return provideHeaderActions((CallForAssistanceStackActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
