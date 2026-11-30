package com.disney.wdpro.base_sales_ui_lib.model.cms;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public CMSTicketSalesManagerImpl m250get() {
        return newInstance((TicketSalesCMSApiClient) this.ticketSalesCMSApiClientProvider.get());
    }
}
