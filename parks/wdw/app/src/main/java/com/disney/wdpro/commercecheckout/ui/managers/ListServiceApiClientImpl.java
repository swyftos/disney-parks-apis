package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.utils.ResponseUtils;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class ListServiceApiClientImpl implements ListServiceApiClient {
    private static final String ENCODE_PATH = "lists-service/dirty-words/default/check";
    private static final String PARAM_TEXT = "text";
    private final j commonsEnvironment;
    private final o crashHelper;
    private final x httpApiClient;
    private boolean isLastName;

    @Inject
    public ListServiceApiClientImpl(x xVar, j jVar, o oVar) {
        this.httpApiClient = xVar;
        this.commonsEnvironment = jVar;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient
    public ListServiceApiClient.DirtyWordCheckResponse checkDirtyWord(String str, boolean z) throws JsonParseException, IOException {
        this.isLastName = z;
        String serviceBaseUrl = this.commonsEnvironment.getServiceBaseUrl();
        l.d dVarY = this.httpApiClient.c(serviceBaseUrl, ListServiceApiClient.DirtyWordCheckResponse.class).e().d().f(ENCODE_PATH).u(PARAM_TEXT, str).m().y(new h.a());
        HashMap map = new HashMap();
        map.put(AdmissionOverviewConstants.ANALYTICS_ENDPOINT, j0.s(serviceBaseUrl).a().a(ENCODE_PATH).c(PARAM_TEXT, str).g().toString());
        map.put(AdmissionOverviewConstants.ANALYTICS_FLOW, "Checkout");
        this.crashHelper.trackTimedActionStart("DirtyWordCheck", map);
        e0 e0Var = null;
        try {
            e0 e0VarI = dVarY.i();
            e = null;
            e0Var = e0VarI;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0Var, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0Var, e);
        map.put(AdmissionOverviewConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put(AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("DirtyWordCheck", map);
        if (e == null) {
            return (ListServiceApiClient.DirtyWordCheckResponse) e0Var.c();
        }
        throw e;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient
    public boolean isDirtyWordFoundInText(ListServiceApiClient.DirtyWordCheckResponse dirtyWordCheckResponse) {
        return dirtyWordCheckResponse.dirtyWordFound;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient
    public boolean isLastName() {
        return this.isLastName;
    }
}
