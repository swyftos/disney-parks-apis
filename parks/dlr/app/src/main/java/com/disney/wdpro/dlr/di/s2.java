package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s2 implements tk0.e<TicketsAndPassesNavigationEntriesProvider> {
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final a1 module;

    private s2(a1 a1Var, tk0.j<com.disney.wdpro.dlr.l> jVar) {
        this.module = a1Var;
        this.dlrNavigationEntriesProvider = jVar;
    }

    public static s2 a(a1 a1Var, tk0.j<com.disney.wdpro.dlr.l> jVar) {
        return new s2(a1Var, jVar);
    }

    public static TicketsAndPassesNavigationEntriesProvider c(a1 a1Var, com.disney.wdpro.dlr.l lVar) {
        return (TicketsAndPassesNavigationEntriesProvider) tk0.i.e(a1Var.T(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesNavigationEntriesProvider get() {
        return c(this.module, (com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get());
    }
}
