package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class r6 implements jm0.e<TicketsAndPassesEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private r6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static r6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new r6(f5Var, jVar);
    }

    public static TicketsAndPassesEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (TicketsAndPassesEnvironment) jm0.i.e(f5Var.M(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
