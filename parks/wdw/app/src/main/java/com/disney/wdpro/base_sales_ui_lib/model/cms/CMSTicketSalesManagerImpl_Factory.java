package com.disney.wdpro.base_sales_ui_lib.model.cms;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class CMSTicketSalesManagerImpl_Factory implements e<CMSTicketSalesManagerImpl> {
    private final j<TicketSalesCMSApiClient> ticketSalesCMSApiClientProvider;

    private CMSTicketSalesManagerImpl_Factory(j<TicketSalesCMSApiClient> jVar) {
        this.ticketSalesCMSApiClientProvider = jVar;
    }

    public static CMSTicketSalesManagerImpl_Factory create(j<TicketSalesCMSApiClient> jVar) {
        return new CMSTicketSalesManagerImpl_Factory(jVar);
    }

    public static CMSTicketSalesManagerImpl newInstance(TicketSalesCMSApiClient ticketSalesCMSApiClient) {
        return new CMSTicketSalesManagerImpl(ticketSalesCMSApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CMSTicketSalesManagerImpl m20get() {
        return newInstance((TicketSalesCMSApiClient) this.ticketSalesCMSApiClientProvider.get());
    }
}
