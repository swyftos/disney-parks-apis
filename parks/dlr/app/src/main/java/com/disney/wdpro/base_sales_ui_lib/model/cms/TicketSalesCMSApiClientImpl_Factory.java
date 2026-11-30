package com.disney.wdpro.base_sales_ui_lib.model.cms;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesCMSApiClientImpl_Factory implements e<TicketSalesCMSApiClientImpl> {
    private final j<TicketSalesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private TicketSalesCMSApiClientImpl_Factory(j<y> jVar, j<TicketSalesEnvironment> jVar2) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static TicketSalesCMSApiClientImpl_Factory create(j<y> jVar, j<TicketSalesEnvironment> jVar2) {
        return new TicketSalesCMSApiClientImpl_Factory(jVar, jVar2);
    }

    public static TicketSalesCMSApiClientImpl newInstance(y yVar, TicketSalesEnvironment ticketSalesEnvironment) {
        return new TicketSalesCMSApiClientImpl(yVar, ticketSalesEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesCMSApiClientImpl m251get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (TicketSalesEnvironment) this.environmentProvider.get());
    }
}
