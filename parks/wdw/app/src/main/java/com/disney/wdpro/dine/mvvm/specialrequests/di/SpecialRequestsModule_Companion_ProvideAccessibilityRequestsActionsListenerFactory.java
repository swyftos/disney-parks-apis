package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsViewModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AccessibilityRequestsDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestsModule_Companion_ProvideAccessibilityRequestsActionsListenerFactory implements e<AccessibilityRequestsDA.ActionsListener> {
    private final j<k<SpecialRequestsViewModel>> factoryProvider;
    private final j<SpecialRequestsFragment> fragmentProvider;

    private SpecialRequestsModule_Companion_ProvideAccessibilityRequestsActionsListenerFactory(j<SpecialRequestsFragment> jVar, j<k<SpecialRequestsViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static SpecialRequestsModule_Companion_ProvideAccessibilityRequestsActionsListenerFactory create(j<SpecialRequestsFragment> jVar, j<k<SpecialRequestsViewModel>> jVar2) {
        return new SpecialRequestsModule_Companion_ProvideAccessibilityRequestsActionsListenerFactory(jVar, jVar2);
    }

    public static AccessibilityRequestsDA.ActionsListener provideAccessibilityRequestsActionsListener(SpecialRequestsFragment specialRequestsFragment, k<SpecialRequestsViewModel> kVar) {
        return (AccessibilityRequestsDA.ActionsListener) i.e(SpecialRequestsModule.INSTANCE.provideAccessibilityRequestsActionsListener(specialRequestsFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AccessibilityRequestsDA.ActionsListener m532get() {
        return provideAccessibilityRequestsActionsListener((SpecialRequestsFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
