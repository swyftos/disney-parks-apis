package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueTakeOverAction;

/* JADX INFO: loaded from: classes32.dex */
public final class u1 implements jm0.e<com.disney.wdpro.commons.v.a> {
    private final m0 module;
    private final jm0.j<VirtualQueueTakeOverAction> virtualQueueTakeOverActionsProvider;

    private u1(m0 m0Var, jm0.j<VirtualQueueTakeOverAction> jVar) {
        this.module = m0Var;
        this.virtualQueueTakeOverActionsProvider = jVar;
    }

    public static u1 a(m0 m0Var, jm0.j<VirtualQueueTakeOverAction> jVar) {
        return new u1(m0Var, jVar);
    }

    public static com.disney.wdpro.commons.v.a c(m0 m0Var, VirtualQueueTakeOverAction virtualQueueTakeOverAction) {
        return (com.disney.wdpro.commons.v.a) jm0.i.e(m0Var.L(virtualQueueTakeOverAction));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.v.a get() {
        return c(this.module, (VirtualQueueTakeOverAction) this.virtualQueueTakeOverActionsProvider.get());
    }
}
