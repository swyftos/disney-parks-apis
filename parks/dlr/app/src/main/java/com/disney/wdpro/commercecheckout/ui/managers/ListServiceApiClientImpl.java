package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.utils.ResponseUtils;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ListServiceApiClientImpl implements ListServiceApiClient {
    private static final String ENCODE_PATH = "lists-service/dirty-words/default/check";
    private static final String PARAM_TEXT = "text";
    private final j commonsEnvironment;
    private final o crashHelper;
    private final y httpApiClient;
    private boolean isLastName;

    @Inject
    public ListServiceApiClientImpl(y yVar, j jVar, o oVar) {
        this.httpApiClient = yVar;
        this.commonsEnvironment = jVar;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient
    public ListServiceApiClient.DirtyWordCheckResponse checkDirtyWord(String str, boolean z) throws JsonParseException, IOException {
        this.isLastName = z;
        String serviceBaseUrl = this.commonsEnvironment.getServiceBaseUrl();
        l.d dVarY = this.httpApiClient.c(serviceBaseUrl, ListServiceApiClient.DirtyWordCheckResponse.class).e().d().f(ENCODE_PATH).u(PARAM_TEXT, str).m().y(new h.a());
        HashMap map = new HashMap();
        map.put("endpoint", k0.s(serviceBaseUrl).a().a(ENCODE_PATH).c(PARAM_TEXT, str).g().toString());
        map.put("flow", "Checkout");
        this.crashHelper.trackTimedActionStart("DirtyWordCheck", map);
        f0 f0Var = null;
        try {
            f0 f0VarI = dVarY.i();
            e = null;
            f0Var = f0VarI;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(f0Var, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(f0Var, e);
        map.put("statusCode", Integer.valueOf(statusCode));
        if (!d.a(conversationIdHeader)) {
            map.put("conversationId", conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("DirtyWordCheck", map);
        if (e == null) {
            return (ListServiceApiClient.DirtyWordCheckResponse) f0Var.c();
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
