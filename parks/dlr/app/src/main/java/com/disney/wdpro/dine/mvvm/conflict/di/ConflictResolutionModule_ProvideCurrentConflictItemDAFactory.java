package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionModule_ProvideCurrentConflictItemDAFactory implements e<c<?, ?>> {
    private final j<CurrentConflictItemAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<CurrentConflictItemDA> delegateAdapterProvider;
    private final ConflictResolutionModule module;

    private ConflictResolutionModule_ProvideCurrentConflictItemDAFactory(ConflictResolutionModule conflictResolutionModule, j<CurrentConflictItemDA> jVar, j<CurrentConflictItemAccessibilityDA> jVar2) {
        this.module = conflictResolutionModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ConflictResolutionModule_ProvideCurrentConflictItemDAFactory create(ConflictResolutionModule conflictResolutionModule, j<CurrentConflictItemDA> jVar, j<CurrentConflictItemAccessibilityDA> jVar2) {
        return new ConflictResolutionModule_ProvideCurrentConflictItemDAFactory(conflictResolutionModule, jVar, jVar2);
    }

    public static c<?, ?> provideCurrentConflictItemDA(ConflictResolutionModule conflictResolutionModule, CurrentConflictItemDA currentConflictItemDA, CurrentConflictItemAccessibilityDA currentConflictItemAccessibilityDA) {
        return (c) i.e(conflictResolutionModule.provideCurrentConflictItemDA(currentConflictItemDA, currentConflictItemAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m280get() {
        return provideCurrentConflictItemDA(this.module, (CurrentConflictItemDA) this.delegateAdapterProvider.get(), (CurrentConflictItemAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
