package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.commons.j;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.business.DestinationCode;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes33.dex */
public class DineCMSApiClientImpl implements DineCMSApiClient {
    private static final String CLIENT_HEADER = "X-Disney-PaySheet-Client";
    private static final String SESSION_HEADER = "X-Disney-PaySheet-Session";
    private j commonsEnvironment;
    private DestinationCode destinationCode;
    private final x oAuthApiClient;
    private String paymentsBaseUrl;

    @Inject
    public DineCMSApiClientImpl(x xVar, j jVar, @Named("paymentsBase") String str, DestinationCode destinationCode) {
        this.oAuthApiClient = xVar;
        this.commonsEnvironment = jVar;
        this.destinationCode = destinationCode;
        this.paymentsBaseUrl = str;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient
    public CardContentResponse fetchCardContentResponse(String str, String str2) throws IOException {
        e0 e0VarI;
        l.d dVarC = this.oAuthApiClient.c(this.paymentsBaseUrl + "v1/util/content", CardContentResponse.class).b().t(CLIENT_HEADER, str).t(SESSION_HEADER, str2).m().c();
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
        CardContentResponse cardContentResponse = (CardContentResponse) e0VarI.c();
        if (cardContentResponse != null) {
            return cardContentResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.DineCMSApiClient
    public CMSResponse getCMSResponse(String str) throws IOException {
        String str2;
        e0 e0VarI;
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
            e0VarI = dVarC.i();
        } catch (IOException e) {
            iOException = e;
            e0VarI = null;
        }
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
