package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class p6 implements jm0.e<TicketSalesEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private p6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static p6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new p6(f5Var, jVar);
    }

    public static TicketSalesEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (TicketSalesEnvironment) jm0.i.e(f5Var.K(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSalesEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
