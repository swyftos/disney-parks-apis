package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class h9 implements tk0.e<OrionVQCustomContentProvider> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final c9 module;
    private final tk0.j<VirtualQueueContentProvider> vqContentProvider;

    private h9(c9 c9Var, tk0.j<VirtualQueueContentProvider> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = c9Var;
        this.vqContentProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static h9 a(c9 c9Var, tk0.j<VirtualQueueContentProvider> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new h9(c9Var, jVar, jVar2);
    }

    public static OrionVQCustomContentProvider c(c9 c9Var, VirtualQueueContentProvider virtualQueueContentProvider, com.disney.wdpro.analytics.o oVar) {
        return (OrionVQCustomContentProvider) tk0.i.e(c9Var.e(virtualQueueContentProvider, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionVQCustomContentProvider get() {
        return c(this.module, (VirtualQueueContentProvider) this.vqContentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
