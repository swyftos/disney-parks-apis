package com.disney.wdpro.dine.mvvm.assistance.di;

import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceStackActivity;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CallForAssistanceActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<CallForAssistanceStackActivity> activityProvider;

    private CallForAssistanceActivityModule_Companion_ProvideNavigatorProviderFactory(j<CallForAssistanceStackActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static CallForAssistanceActivityModule_Companion_ProvideNavigatorProviderFactory create(j<CallForAssistanceStackActivity> jVar) {
        return new CallForAssistanceActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(CallForAssistanceStackActivity callForAssistanceStackActivity) {
        return (NavigatorProvider) i.e(CallForAssistanceActivityModule.INSTANCE.provideNavigatorProvider(callForAssistanceStackActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m91get() {
        return provideNavigatorProvider((CallForAssistanceStackActivity) this.activityProvider.get());
    }
}
