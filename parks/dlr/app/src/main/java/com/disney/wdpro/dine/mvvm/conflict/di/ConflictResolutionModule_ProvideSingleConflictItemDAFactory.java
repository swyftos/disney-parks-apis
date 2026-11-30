package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_ProvideSingleConflictItemDAFactory implements e<c<?, ?>> {
    private final ConflictResolutionModule module;
    private final j<SingleConflictItemDA> singleConflictItemDAProvider;

    private ConflictResolutionModule_ProvideSingleConflictItemDAFactory(ConflictResolutionModule conflictResolutionModule, j<SingleConflictItemDA> jVar) {
        this.module = conflictResolutionModule;
        this.singleConflictItemDAProvider = jVar;
    }

    public static ConflictResolutionModule_ProvideSingleConflictItemDAFactory create(ConflictResolutionModule conflictResolutionModule, j<SingleConflictItemDA> jVar) {
        return new ConflictResolutionModule_ProvideSingleConflictItemDAFactory(conflictResolutionModule, jVar);
    }

    public static c<?, ?> provideSingleConflictItemDA(ConflictResolutionModule conflictResolutionModule, SingleConflictItemDA singleConflictItemDA) {
        return (c) i.e(conflictResolutionModule.provideSingleConflictItemDA(singleConflictItemDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m284get() {
        return provideSingleConflictItemDA(this.module, (SingleConflictItemDA) this.singleConflictItemDAProvider.get());
    }
}
