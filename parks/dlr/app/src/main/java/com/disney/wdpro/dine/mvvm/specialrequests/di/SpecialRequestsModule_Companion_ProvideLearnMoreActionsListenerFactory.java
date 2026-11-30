package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsViewModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsModule_Companion_ProvideLearnMoreActionsListenerFactory implements e<LearnMoreDA.ActionsListener> {
    private final j<k<SpecialRequestsViewModel>> factoryProvider;
    private final j<SpecialRequestsFragment> fragmentProvider;

    private SpecialRequestsModule_Companion_ProvideLearnMoreActionsListenerFactory(j<SpecialRequestsFragment> jVar, j<k<SpecialRequestsViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static SpecialRequestsModule_Companion_ProvideLearnMoreActionsListenerFactory create(j<SpecialRequestsFragment> jVar, j<k<SpecialRequestsViewModel>> jVar2) {
        return new SpecialRequestsModule_Companion_ProvideLearnMoreActionsListenerFactory(jVar, jVar2);
    }

    public static LearnMoreDA.ActionsListener provideLearnMoreActionsListener(SpecialRequestsFragment specialRequestsFragment, k<SpecialRequestsViewModel> kVar) {
        return (LearnMoreDA.ActionsListener) i.e(SpecialRequestsModule.INSTANCE.provideLearnMoreActionsListener(specialRequestsFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LearnMoreDA.ActionsListener m454get() {
        return provideLearnMoreActionsListener((SpecialRequestsFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
