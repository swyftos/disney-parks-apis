package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.google.common.base.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DscribeApiClientImpl implements DscribeApiClient {
    private o crashHelper;
    private final SpecialEventsEnvironment environment;
    private final y oAuthApiClient;

    @Inject
    public DscribeApiClientImpl(y yVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar) {
        s.s(yVar);
        s.s(specialEventsEnvironment);
        this.oAuthApiClient = yVar;
        this.environment = specialEventsEnvironment;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.secommerce.api.cms.DscribeApiClient
    public DscribeResponse getDscribeResponse(DscribeRequestData dscribeRequestData) throws Throwable {
        Throwable th;
        f0 f0VarI;
        List listA;
        int iD;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getSpecialEventsDscribeUrl(), dscribeRequestData.getToken()), DscribeResponse.class).e().m().c();
        k0.c cVarA = k0.s(String.format(this.environment.getSpecialEventsDscribeUrl(), dscribeRequestData.getToken())).a();
        HashMap map = new HashMap();
        map.put(SpecialEventCommerceConstants.ANALYTICS_ENDPOINT, cVarA.g().toString());
        map.put(SpecialEventCommerceConstants.ANALYTICS_FLOW, "SpecialEvents");
        if (!com.google.common.base.y.b(dscribeRequestData.getToken())) {
            if (dscribeRequestData.getToken().contains(SpecialEventCommerceConstants.DISCLAIMER_TOKEN)) {
                this.crashHelper.trackTimedActionStart(SpecialEventCommerceConstants.ANALYTICS_IMPORTANT_DETAILS, map);
            } else {
                this.crashHelper.trackTimedActionStart("LearnMore", map);
            }
        }
        try {
            f0VarI = dVarC.i();
            th = null;
        } catch (IOException e) {
            th = e;
            f0VarI = null;
        }
        if (f0VarI != null) {
            iD = f0VarI.d();
            listA = f0VarI.a(SpecialEventCommerceConstants.X_CONVERSATION_ID);
        } else if (th instanceof j0) {
            j0 j0Var = (j0) th;
            int statusCode = j0Var.getStatusCode();
            Map headers = j0Var.getHeaders();
            listA = headers != null ? (List) headers.get(SpecialEventCommerceConstants.X_CONVERSATION_ID) : null;
            iD = statusCode;
        } else {
            listA = null;
            iD = 0;
        }
        map.put("statusCode", Integer.valueOf(iD));
        if (!d.a(listA)) {
            map.put(SpecialEventCommerceConstants.ANALYTICS_CONVERSATION_ID, listA.get(0));
        }
        if (!com.google.common.base.y.b(dscribeRequestData.getToken())) {
            if (dscribeRequestData.getToken().contains(SpecialEventCommerceConstants.DISCLAIMER_TOKEN)) {
                this.crashHelper.trackTimedActionUpdate(SpecialEventCommerceConstants.ANALYTICS_IMPORTANT_DETAILS, map);
            } else {
                this.crashHelper.trackTimedActionUpdate("LearnMore", map);
            }
        }
        if (th != null) {
            throw th;
        }
        DscribeResponse dscribeResponse = (DscribeResponse) f0VarI.c();
        if (dscribeResponse != null) {
            return dscribeResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(f0VarI.d())));
    }
}
