package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m350get() {
        return provideSingleConflictItemDA(this.module, (SingleConflictItemDA) this.singleConflictItemDAProvider.get());
    }
}
