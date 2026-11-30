package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.OrSeparatorDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_ProvideOrSeparatorDAFactory implements e<c<?, ?>> {
    private final j<OrSeparatorDA> delegateAdapterProvider;
    private final ConflictResolutionModule module;

    private ConflictResolutionModule_ProvideOrSeparatorDAFactory(ConflictResolutionModule conflictResolutionModule, j<OrSeparatorDA> jVar) {
        this.module = conflictResolutionModule;
        this.delegateAdapterProvider = jVar;
    }

    public static ConflictResolutionModule_ProvideOrSeparatorDAFactory create(ConflictResolutionModule conflictResolutionModule, j<OrSeparatorDA> jVar) {
        return new ConflictResolutionModule_ProvideOrSeparatorDAFactory(conflictResolutionModule, jVar);
    }

    public static c<?, ?> provideOrSeparatorDA(ConflictResolutionModule conflictResolutionModule, OrSeparatorDA orSeparatorDA) {
        return (c) i.e(conflictResolutionModule.provideOrSeparatorDA(orSeparatorDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m283get() {
        return provideOrSeparatorDA(this.module, (OrSeparatorDA) this.delegateAdapterProvider.get());
    }
}
