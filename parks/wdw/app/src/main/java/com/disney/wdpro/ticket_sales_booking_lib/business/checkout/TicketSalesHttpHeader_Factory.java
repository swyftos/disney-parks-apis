package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.commons.n;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class TicketSalesHttpHeader_Factory implements e<TicketSalesHttpHeader> {
    private final j<n> parkAppConfigurationProvider;

    private TicketSalesHttpHeader_Factory(j<n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static TicketSalesHttpHeader_Factory create(j<n> jVar) {
        return new TicketSalesHttpHeader_Factory(jVar);
    }

    public static TicketSalesHttpHeader newInstance(n nVar) {
        return new TicketSalesHttpHeader(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesHttpHeader m289get() {
        return newInstance((n) this.parkAppConfigurationProvider.get());
    }
}
