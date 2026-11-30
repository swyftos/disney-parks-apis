package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.google.common.base.s;
import com.google.common.base.y;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class DscribeApiClientImpl implements DscribeApiClient {
    private o crashHelper;
    private final SpecialEventsEnvironment environment;
    private final x oAuthApiClient;

    @Inject
    public DscribeApiClientImpl(x xVar, SpecialEventsEnvironment specialEventsEnvironment, o oVar) {
        s.s(xVar);
        s.s(specialEventsEnvironment);
        this.oAuthApiClient = xVar;
        this.environment = specialEventsEnvironment;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.secommerce.api.cms.DscribeApiClient
    public DscribeResponse getDscribeResponse(DscribeRequestData dscribeRequestData) throws Throwable {
        Throwable th;
        e0 e0VarI;
        List listA;
        int iD;
        l.d dVarC = this.oAuthApiClient.c(String.format(this.environment.getSpecialEventsDscribeUrl(), dscribeRequestData.getToken()), DscribeResponse.class).e().m().c();
        j0.c cVarA = j0.s(String.format(this.environment.getSpecialEventsDscribeUrl(), dscribeRequestData.getToken())).a();
        HashMap map = new HashMap();
        map.put(SpecialEventCommerceConstants.ANALYTICS_ENDPOINT, cVarA.g().toString());
        map.put(SpecialEventCommerceConstants.ANALYTICS_FLOW, "SpecialEvents");
        if (!y.b(dscribeRequestData.getToken())) {
            if (dscribeRequestData.getToken().contains(SpecialEventCommerceConstants.DISCLAIMER_TOKEN)) {
                this.crashHelper.trackTimedActionStart(SpecialEventCommerceConstants.ANALYTICS_IMPORTANT_DETAILS, map);
            } else {
                this.crashHelper.trackTimedActionStart("LearnMore", map);
            }
        }
        try {
            e0VarI = dVarC.i();
            th = null;
        } catch (IOException e) {
            th = e;
            e0VarI = null;
        }
        if (e0VarI != null) {
            iD = e0VarI.d();
            listA = e0VarI.a(SpecialEventCommerceConstants.X_CONVERSATION_ID);
        } else if (th instanceof i0) {
            i0 i0Var = (i0) th;
            int statusCode = i0Var.getStatusCode();
            Map headers = i0Var.getHeaders();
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
        if (!y.b(dscribeRequestData.getToken())) {
            if (dscribeRequestData.getToken().contains(SpecialEventCommerceConstants.DISCLAIMER_TOKEN)) {
                this.crashHelper.trackTimedActionUpdate(SpecialEventCommerceConstants.ANALYTICS_IMPORTANT_DETAILS, map);
            } else {
                this.crashHelper.trackTimedActionUpdate("LearnMore", map);
            }
        }
        if (th != null) {
            throw th;
        }
        DscribeResponse dscribeResponse = (DscribeResponse) e0VarI.c();
        if (dscribeResponse != null) {
            return dscribeResponse;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
    }
}
