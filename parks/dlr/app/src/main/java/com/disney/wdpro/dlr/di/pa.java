package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class pa implements tk0.e<TicketSalesEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final ma module;

    private pa(ma maVar, tk0.j<DLREnvironment> jVar) {
        this.module = maVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static pa a(ma maVar, tk0.j<DLREnvironment> jVar) {
        return new pa(maVar, jVar);
    }

    public static TicketSalesEnvironment c(ma maVar, DLREnvironment dLREnvironment) {
        return (TicketSalesEnvironment) tk0.i.e(maVar.d(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSalesEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
