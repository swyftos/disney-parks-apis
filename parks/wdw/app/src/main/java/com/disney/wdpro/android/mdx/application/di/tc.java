package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class tc implements jm0.e<OrionVQCustomContentProvider> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final nc module;
    private final jm0.j<VirtualQueueContentProvider> vqContentProvider;

    private tc(nc ncVar, jm0.j<VirtualQueueContentProvider> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = ncVar;
        this.vqContentProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static tc a(nc ncVar, jm0.j<VirtualQueueContentProvider> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new tc(ncVar, jVar, jVar2);
    }

    public static OrionVQCustomContentProvider c(nc ncVar, VirtualQueueContentProvider virtualQueueContentProvider, com.disney.wdpro.analytics.o oVar) {
        return (OrionVQCustomContentProvider) jm0.i.e(ncVar.h(virtualQueueContentProvider, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionVQCustomContentProvider get() {
        return c(this.module, (VirtualQueueContentProvider) this.vqContentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
