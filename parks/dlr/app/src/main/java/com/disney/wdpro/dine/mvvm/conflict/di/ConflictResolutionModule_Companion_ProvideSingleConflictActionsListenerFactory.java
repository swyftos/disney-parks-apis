package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_Companion_ProvideSingleConflictActionsListenerFactory implements e<SingleConflictItemDA.ActionsListener> {
    private final j<k<ConflictResolutionViewModel>> factoryProvider;
    private final j<ConflictResolutionFragment> fragmentProvider;

    private ConflictResolutionModule_Companion_ProvideSingleConflictActionsListenerFactory(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ConflictResolutionModule_Companion_ProvideSingleConflictActionsListenerFactory create(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        return new ConflictResolutionModule_Companion_ProvideSingleConflictActionsListenerFactory(jVar, jVar2);
    }

    public static SingleConflictItemDA.ActionsListener provideSingleConflictActionsListener(ConflictResolutionFragment conflictResolutionFragment, k<ConflictResolutionViewModel> kVar) {
        return (SingleConflictItemDA.ActionsListener) i.e(ConflictResolutionModule.INSTANCE.provideSingleConflictActionsListener(conflictResolutionFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleConflictItemDA.ActionsListener m278get() {
        return provideSingleConflictActionsListener((ConflictResolutionFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
