package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;

/* JADX INFO: loaded from: classes32.dex */
public final class n7 implements jm0.e<TicketSalesHostContext> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final i7 module;

    private n7(i7 i7Var, jm0.j<Context> jVar, jm0.j<GlobalResourceManager> jVar2) {
        this.module = i7Var;
        this.contextProvider = jVar;
        this.globalResourceManagerProvider = jVar2;
    }

    public static n7 a(i7 i7Var, jm0.j<Context> jVar, jm0.j<GlobalResourceManager> jVar2) {
        return new n7(i7Var, jVar, jVar2);
    }

    public static TicketSalesHostContext c(i7 i7Var, Context context, GlobalResourceManager globalResourceManager) {
        return (TicketSalesHostContext) jm0.i.e(i7Var.e(context, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSalesHostContext get() {
        return c(this.module, (Context) this.contextProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
