package com.disney.wdpro.base_sales_ui_lib.model.cms;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes34.dex */
public class TicketSalesCMSApiClientImpl implements TicketSalesCMSApiClient {
    private final TicketSalesEnvironment environment;
    private final x oAuthApiClient;

    @Inject
    public TicketSalesCMSApiClientImpl(x xVar, TicketSalesEnvironment ticketSalesEnvironment) {
        this.oAuthApiClient = xVar;
        this.environment = ticketSalesEnvironment;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClient
    public CMSTicketSalesResponse getCMSResponse(String str) throws IOException {
        e0 e0VarI;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getCMSUrl(), str), CMSTicketSalesResponse.class).e().m().c();
        IOException iOException = null;
        try {
            e0VarI = dVarC.i();
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        if (iOException != null) {
            throw iOException;
        }
        CMSTicketSalesResponse cMSTicketSalesResponse = (CMSTicketSalesResponse) e0VarI.c();
        if (cMSTicketSalesResponse != null) {
            return cMSTicketSalesResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }
}
