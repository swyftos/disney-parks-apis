package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.commons.j;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.DestinationCode;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineCMSApiClientImpl implements DineCMSApiClient {
    private static final String CLIENT_HEADER = "X-Disney-PaySheet-Client";
    private static final String SESSION_HEADER = "X-Disney-PaySheet-Session";
    private j commonsEnvironment;
    private DestinationCode destinationCode;
    private final y oAuthApiClient;
    private String paymentsBaseUrl;

    @Inject
    public DineCMSApiClientImpl(y yVar, j jVar, @Named("paymentsBase") String str, DestinationCode destinationCode) {
        this.oAuthApiClient = yVar;
        this.commonsEnvironment = jVar;
        this.destinationCode = destinationCode;
        this.paymentsBaseUrl = str;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient
    public CardContentResponse fetchCardContentResponse(String str, String str2) throws IOException {
        f0 f0VarI;
        l.d dVarC = this.oAuthApiClient.c(this.paymentsBaseUrl + "v1/util/content", CardContentResponse.class).b().t(CLIENT_HEADER, str).t(SESSION_HEADER, str2).m().c();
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
        CardContentResponse cardContentResponse = (CardContentResponse) f0VarI.c();
        if (cardContentResponse != null) {
            return cardContentResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient
    public CMSResponse getCMSResponse(String str) throws IOException {
        String str2;
        f0 f0VarI;
        String str3 = this.destinationCode.getDestinationCode().equalsIgnoreCase(DestinationCode.WDW.getDestinationCode()) ? CMSResponse.WDW_CMS_RESOURCES_PREFIX : CMSResponse.DLR_CMS_RESOURCES_PREFIX;
        String serviceBaseUrl = this.commonsEnvironment.getServiceBaseUrl();
        if (serviceBaseUrl.contains("latest")) {
            str2 = "preview";
        } else {
            str2 = serviceBaseUrl.contains("stage") ? "preview2" : "live";
        }
        l.d dVarC = this.oAuthApiClient.c(String.format(this.commonsEnvironment.getServiceBaseUrl() + "/content-service/environments/" + str2 + "/resource-bundles/" + str3 + ".%s", str), CMSResponse.class).e().m().c();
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
        CMSResponse cMSResponse = (CMSResponse) f0VarI.c();
        if (cMSResponse != null) {
            return cMSResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }
}
