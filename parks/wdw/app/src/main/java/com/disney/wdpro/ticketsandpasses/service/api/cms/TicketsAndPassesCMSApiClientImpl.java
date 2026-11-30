package com.disney.wdpro.ticketsandpasses.service.api.cms;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.cms.CMSResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesCMSApiClientImpl implements TicketsAndPassesCMSApiClient {
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final x oAuthApiClient;

    @Inject
    public TicketsAndPassesCMSApiClientImpl(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = xVar;
        this.environment = ticketsAndPassesEnvironment;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClient
    public CMSResponse getCMSResponse(String str) throws IOException {
        IOException iOException;
        e0 e0VarI;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getCMSUrl(), str), CMSResponse.class).e().m().c();
        this.crashHelper.trackTimedActionStart(j0.s(String.format(this.environment.getCMSUrl(), str)).a().g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_CMS, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            e0VarI = dVarC.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_CMS, ResponseUtils.getStatusCode(e0VarI, iOException), ResponseUtils.getConversationIdHeader(e0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        CMSResponse cMSResponse = (CMSResponse) e0VarI.c();
        if (cMSResponse != null) {
            return cMSResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }
}
