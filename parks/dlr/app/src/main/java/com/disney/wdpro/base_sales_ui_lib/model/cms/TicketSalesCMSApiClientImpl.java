package com.disney.wdpro.base_sales_ui_lib.model.cms;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketSalesCMSApiClientImpl implements TicketSalesCMSApiClient {
    private final TicketSalesEnvironment environment;
    private final y oAuthApiClient;

    @Inject
    public TicketSalesCMSApiClientImpl(y yVar, TicketSalesEnvironment ticketSalesEnvironment) {
        this.oAuthApiClient = yVar;
        this.environment = ticketSalesEnvironment;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClient
    public CMSTicketSalesResponse getCMSResponse(String str) throws IOException {
        f0 f0VarI;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getCMSUrl(), str), CMSTicketSalesResponse.class).e().m().c();
        IOException iOException = null;
        try {
            f0VarI = dVarC.i();
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        if (iOException != null) {
            throw iOException;
        }
        CMSTicketSalesResponse cMSTicketSalesResponse = (CMSTicketSalesResponse) f0VarI.c();
        if (cMSTicketSalesResponse != null) {
            return cMSTicketSalesResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }
}
