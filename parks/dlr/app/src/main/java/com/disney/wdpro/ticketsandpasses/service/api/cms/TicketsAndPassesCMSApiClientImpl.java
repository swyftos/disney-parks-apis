package com.disney.wdpro.ticketsandpasses.service.api.cms;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.cms.CMSResponse;
import com.disney.wdpro.ticketsandpasses.service.util.ResponseUtils;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketsAndPassesCMSApiClientImpl implements TicketsAndPassesCMSApiClient {
    private final TnPClientServicesNewRelicCrashHelper crashHelper;
    private final TicketsAndPassesEnvironment environment;
    private final y oAuthApiClient;

    @Inject
    public TicketsAndPassesCMSApiClientImpl(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        this.oAuthApiClient = yVar;
        this.environment = ticketsAndPassesEnvironment;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    @Override // com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClient
    public CMSResponse getCMSResponse(String str) throws IOException {
        IOException iOException;
        f0 f0VarI;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getCMSUrl(), str), CMSResponse.class).e().m().c();
        this.crashHelper.trackTimedActionStart(k0.s(String.format(this.environment.getCMSUrl(), str)).a().g().toString(), TicketAndPassesServiceConstants.ANALYTICS_FETCH_CMS, TicketAndPassesServiceConstants.ANALYTICS_TNP);
        try {
            f0VarI = dVarC.i();
            iOException = null;
        } catch (IOException e) {
            iOException = e;
            f0VarI = null;
        }
        this.crashHelper.trackTimedActionUpdate(TicketAndPassesServiceConstants.ANALYTICS_FETCH_CMS, ResponseUtils.getStatusCode(f0VarI, iOException), ResponseUtils.getConversationIdHeader(f0VarI, iOException), null);
        if (iOException != null) {
            throw iOException;
        }
        CMSResponse cMSResponse = (CMSResponse) f0VarI.c();
        if (cMSResponse != null) {
            return cMSResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }
}
