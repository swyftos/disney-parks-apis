package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m346get() {
        return provideCurrentConflictItemDA(this.module, (CurrentConflictItemDA) this.delegateAdapterProvider.get(), (CurrentConflictItemAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
