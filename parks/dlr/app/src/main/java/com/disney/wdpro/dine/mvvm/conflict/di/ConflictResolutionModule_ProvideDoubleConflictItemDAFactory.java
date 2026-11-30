package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_ProvideDoubleConflictItemDAFactory implements e<c<?, ?>> {
    private final j<DoubleConflictItemDA> doubleConflictItemDAProvider;
    private final ConflictResolutionModule module;

    private ConflictResolutionModule_ProvideDoubleConflictItemDAFactory(ConflictResolutionModule conflictResolutionModule, j<DoubleConflictItemDA> jVar) {
        this.module = conflictResolutionModule;
        this.doubleConflictItemDAProvider = jVar;
    }

    public static ConflictResolutionModule_ProvideDoubleConflictItemDAFactory create(ConflictResolutionModule conflictResolutionModule, j<DoubleConflictItemDA> jVar) {
        return new ConflictResolutionModule_ProvideDoubleConflictItemDAFactory(conflictResolutionModule, jVar);
    }

    public static c<?, ?> provideDoubleConflictItemDA(ConflictResolutionModule conflictResolutionModule, DoubleConflictItemDA doubleConflictItemDA) {
        return (c) i.e(conflictResolutionModule.provideDoubleConflictItemDA(doubleConflictItemDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m282get() {
        return provideDoubleConflictItemDA(this.module, (DoubleConflictItemDA) this.doubleConflictItemDAProvider.get());
    }
}
