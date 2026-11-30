package com.disney.wdpro.base_sales_ui_lib.model.cms;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesCMSApiClientImpl_Factory implements e<TicketSalesCMSApiClientImpl> {
    private final j<TicketSalesEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;

    private TicketSalesCMSApiClientImpl_Factory(j<x> jVar, j<TicketSalesEnvironment> jVar2) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static TicketSalesCMSApiClientImpl_Factory create(j<x> jVar, j<TicketSalesEnvironment> jVar2) {
        return new TicketSalesCMSApiClientImpl_Factory(jVar, jVar2);
    }

    public static TicketSalesCMSApiClientImpl newInstance(x xVar, TicketSalesEnvironment ticketSalesEnvironment) {
        return new TicketSalesCMSApiClientImpl(xVar, ticketSalesEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesCMSApiClientImpl m21get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (TicketSalesEnvironment) this.environmentProvider.get());
    }
}
