package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_Companion_ProvideDoubleConflictActionsListenerFactory implements e<DoubleConflictItemDA.ActionsListener> {
    private final j<k<ConflictResolutionViewModel>> factoryProvider;
    private final j<ConflictResolutionFragment> fragmentProvider;

    private ConflictResolutionModule_Companion_ProvideDoubleConflictActionsListenerFactory(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ConflictResolutionModule_Companion_ProvideDoubleConflictActionsListenerFactory create(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        return new ConflictResolutionModule_Companion_ProvideDoubleConflictActionsListenerFactory(jVar, jVar2);
    }

    public static DoubleConflictItemDA.ActionsListener provideDoubleConflictActionsListener(ConflictResolutionFragment conflictResolutionFragment, k<ConflictResolutionViewModel> kVar) {
        return (DoubleConflictItemDA.ActionsListener) i.e(ConflictResolutionModule.INSTANCE.provideDoubleConflictActionsListener(conflictResolutionFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DoubleConflictItemDA.ActionsListener m277get() {
        return provideDoubleConflictActionsListener((ConflictResolutionFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
