package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.commons.n;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class TicketSalesHttpHeader {
    private final String httpHeader;

    @Inject
    public TicketSalesHttpHeader(n nVar) {
        StringBuilder sb = new StringBuilder(nVar.h() + "/" + nVar.f());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" ");
        sb2.append(System.getProperty("http.agent"));
        sb.append(sb2.toString());
        this.httpHeader = sb.toString();
    }

    public String getHttpHeader() {
        return this.httpHeader;
    }
}
