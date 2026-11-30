package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class oa implements jm0.e<VirtualQueueNavigationEntriesProvider> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final la module;
    private final jm0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private oa(la laVar, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2) {
        this.module = laVar;
        this.facilityConfigProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
    }

    public static oa a(la laVar, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2) {
        return new oa(laVar, jVar, jVar2);
    }

    public static VirtualQueueNavigationEntriesProvider c(la laVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return (VirtualQueueNavigationEntriesProvider) jm0.i.e(laVar.c(y0Var, ticketsAndPassesConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueNavigationEntriesProvider get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}
