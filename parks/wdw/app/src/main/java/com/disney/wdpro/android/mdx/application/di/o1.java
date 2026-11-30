package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class o1 implements jm0.e<TicketsAndPassesNavigationEntriesProvider> {
    private final m0 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProvider;

    private o1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar) {
        this.module = m0Var;
        this.wdwNavigationEntriesProvider = jVar;
    }

    public static o1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar) {
        return new o1(m0Var, jVar);
    }

    public static TicketsAndPassesNavigationEntriesProvider c(m0 m0Var, com.disney.wdpro.android.mdx.application.n nVar) {
        return (TicketsAndPassesNavigationEntriesProvider) jm0.i.e(m0Var.F(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesNavigationEntriesProvider get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProvider.get());
    }
}
