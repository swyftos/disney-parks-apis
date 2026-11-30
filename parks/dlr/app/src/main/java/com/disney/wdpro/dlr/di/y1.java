package com.disney.wdpro.dlr.di;

import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueLifeCycle;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y1 implements tk0.e<com.disney.wdpro.park.finder.b> {
    private final a1 module;
    private final tk0.j<VirtualQueueLifeCycle> virtualQueueLifeCycleProvider;

    private y1(a1 a1Var, tk0.j<VirtualQueueLifeCycle> jVar) {
        this.module = a1Var;
        this.virtualQueueLifeCycleProvider = jVar;
    }

    public static y1 a(a1 a1Var, tk0.j<VirtualQueueLifeCycle> jVar) {
        return new y1(a1Var, jVar);
    }

    public static com.disney.wdpro.park.finder.b c(a1 a1Var, VirtualQueueLifeCycle virtualQueueLifeCycle) {
        return (com.disney.wdpro.park.finder.b) tk0.i.e(a1Var.z(virtualQueueLifeCycle));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.finder.b get() {
        return c(this.module, (VirtualQueueLifeCycle) this.virtualQueueLifeCycleProvider.get());
    }
}
