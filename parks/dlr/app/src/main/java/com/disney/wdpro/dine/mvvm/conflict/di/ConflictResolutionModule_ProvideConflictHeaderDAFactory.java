package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_ProvideConflictHeaderDAFactory implements e<c<?, ?>> {
    private final j<ConflictHeaderDA> delegateAdapterProvider;
    private final ConflictResolutionModule module;

    private ConflictResolutionModule_ProvideConflictHeaderDAFactory(ConflictResolutionModule conflictResolutionModule, j<ConflictHeaderDA> jVar) {
        this.module = conflictResolutionModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ConflictResolutionModule_ProvideConflictHeaderDAFactory create(ConflictResolutionModule conflictResolutionModule, j<ConflictHeaderDA> jVar) {
        return new ConflictResolutionModule_ProvideConflictHeaderDAFactory(conflictResolutionModule, jVar);
    }

    public static c<?, ?> provideConflictHeaderDA(ConflictResolutionModule conflictResolutionModule, ConflictHeaderDA conflictHeaderDA) {
        return (c) i.e(conflictResolutionModule.provideConflictHeaderDA(conflictHeaderDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m279get() {
        return provideConflictHeaderDA(this.module, (ConflictHeaderDA) this.delegateAdapterProvider.get());
    }
}
