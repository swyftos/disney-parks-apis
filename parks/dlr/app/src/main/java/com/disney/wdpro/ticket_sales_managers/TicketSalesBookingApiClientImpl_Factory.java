package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.TicketSalesHttpHeader;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesBookingApiClientImpl_Factory implements e<TicketSalesBookingApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<y> httpApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<TicketSalesEnvironment> ticketSalesEnvironmentProvider;
    private final j<TicketSalesHttpHeader> ticketSalesHttpHeaderProvider;

    private TicketSalesBookingApiClientImpl_Factory(j<y> jVar, j<TicketSalesEnvironment> jVar2, j<n> jVar3, j<TicketSalesHttpHeader> jVar4, j<o> jVar5) {
        this.httpApiClientProvider = jVar;
        this.ticketSalesEnvironmentProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.ticketSalesHttpHeaderProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static TicketSalesBookingApiClientImpl_Factory create(j<y> jVar, j<TicketSalesEnvironment> jVar2, j<n> jVar3, j<TicketSalesHttpHeader> jVar4, j<o> jVar5) {
        return new TicketSalesBookingApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketSalesBookingApiClientImpl newInstance(y yVar, TicketSalesEnvironment ticketSalesEnvironment, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar) {
        return new TicketSalesBookingApiClientImpl(yVar, ticketSalesEnvironment, nVar, ticketSalesHttpHeader, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesBookingApiClientImpl m9get() {
        return newInstance((y) this.httpApiClientProvider.get(), (TicketSalesEnvironment) this.ticketSalesEnvironmentProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TicketSalesHttpHeader) this.ticketSalesHttpHeaderProvider.get(), (o) this.crashHelperProvider.get());
    }
}
