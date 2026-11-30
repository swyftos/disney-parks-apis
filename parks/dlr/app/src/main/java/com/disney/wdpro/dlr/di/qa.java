package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class qa implements tk0.e<TicketSalesHostContext> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final ma module;

    private qa(ma maVar, tk0.j<Context> jVar, tk0.j<GlobalResourceManager> jVar2) {
        this.module = maVar;
        this.contextProvider = jVar;
        this.globalResourceManagerProvider = jVar2;
    }

    public static qa a(ma maVar, tk0.j<Context> jVar, tk0.j<GlobalResourceManager> jVar2) {
        return new qa(maVar, jVar, jVar2);
    }

    public static TicketSalesHostContext c(ma maVar, Context context, GlobalResourceManager globalResourceManager) {
        return (TicketSalesHostContext) tk0.i.e(maVar.e(context, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSalesHostContext get() {
        return c(this.module, (Context) this.contextProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
