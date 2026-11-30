package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ConflictResolutionModule_Companion_ProvideCurrentConflictActionsListenerFactory implements e<CurrentConflictItemDA.ActionsListener> {
    private final j<k<ConflictResolutionViewModel>> factoryProvider;
    private final j<ConflictResolutionFragment> fragmentProvider;

    private ConflictResolutionModule_Companion_ProvideCurrentConflictActionsListenerFactory(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static ConflictResolutionModule_Companion_ProvideCurrentConflictActionsListenerFactory create(j<ConflictResolutionFragment> jVar, j<k<ConflictResolutionViewModel>> jVar2) {
        return new ConflictResolutionModule_Companion_ProvideCurrentConflictActionsListenerFactory(jVar, jVar2);
    }

    public static CurrentConflictItemDA.ActionsListener provideCurrentConflictActionsListener(ConflictResolutionFragment conflictResolutionFragment, k<ConflictResolutionViewModel> kVar) {
        return (CurrentConflictItemDA.ActionsListener) i.e(ConflictResolutionModule.INSTANCE.provideCurrentConflictActionsListener(conflictResolutionFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CurrentConflictItemDA.ActionsListener m342get() {
        return provideCurrentConflictActionsListener((ConflictResolutionFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
