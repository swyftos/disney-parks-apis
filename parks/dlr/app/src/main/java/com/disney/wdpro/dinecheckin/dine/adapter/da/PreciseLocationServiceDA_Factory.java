package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreciseLocationServiceDA_Factory implements e<PreciseLocationServiceDA> {
    private final j<PreciseLocationServiceDA.ActionListener> actionListenerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;

    private PreciseLocationServiceDA_Factory(j<PreciseLocationServiceDA.ActionListener> jVar, j<DineCheckInCopyProvider> jVar2) {
        this.actionListenerProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static PreciseLocationServiceDA_Factory create(j<PreciseLocationServiceDA.ActionListener> jVar, j<DineCheckInCopyProvider> jVar2) {
        return new PreciseLocationServiceDA_Factory(jVar, jVar2);
    }

    public static PreciseLocationServiceDA newInstance(PreciseLocationServiceDA.ActionListener actionListener, DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new PreciseLocationServiceDA(actionListener, dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreciseLocationServiceDA m127get() {
        return newInstance((PreciseLocationServiceDA.ActionListener) this.actionListenerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
