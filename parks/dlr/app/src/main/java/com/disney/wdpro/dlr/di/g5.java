package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g5 implements tk0.e<VirtualQueueNavigationEntriesProvider> {
    private final d5 module;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private g5(d5 d5Var, tk0.j<TicketsAndPassesConfiguration> jVar) {
        this.module = d5Var;
        this.ticketsAndPassesConfigurationProvider = jVar;
    }

    public static g5 a(d5 d5Var, tk0.j<TicketsAndPassesConfiguration> jVar) {
        return new g5(d5Var, jVar);
    }

    public static VirtualQueueNavigationEntriesProvider c(d5 d5Var, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return (VirtualQueueNavigationEntriesProvider) tk0.i.e(d5Var.c(ticketsAndPassesConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueNavigationEntriesProvider get() {
        return c(this.module, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}
