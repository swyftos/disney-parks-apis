package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p implements tk0.e<TicketsAndPassesEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a module;

    private p(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static p a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new p(aVar, jVar);
    }

    public static TicketsAndPassesEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (TicketsAndPassesEnvironment) tk0.i.e(aVar.o(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
