package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.NewRelicConstants;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.ResponseUtils;
import com.google.common.base.y;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes21.dex */
public class ListServiceApiClientImpl implements ListServiceApiClient {
    private o crashHelper;
    private final x httpApiClient;
    private final ServiceBaseUrlApiClient serviceBaseUrlApiClient;

    public static class DirtyWordCheckRequest {
        private final String text;

        public DirtyWordCheckRequest(String str) {
            this.text = str;
        }
    }

    public static class DirtyWordCheckResponse {
        private boolean dirtyWordFound;
    }

    @Inject
    public ListServiceApiClientImpl(x xVar, ServiceBaseUrlApiClient serviceBaseUrlApiClient, o oVar) {
        this.httpApiClient = xVar;
        this.serviceBaseUrlApiClient = serviceBaseUrlApiClient;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient
    public boolean isDirtyWordFoundInText(String str) {
        if (y.b(str)) {
            return false;
        }
        try {
            String serviceBaseUrl = this.serviceBaseUrlApiClient.getServiceBaseUrl();
            l.d dVarY = this.httpApiClient.c(serviceBaseUrl, DirtyWordCheckResponse.class).e().d().f("lists-service/dirty-words/default/check").u("text", str).m().y(new h.a());
            j0 j0VarG = j0.s(serviceBaseUrl).a().a("lists-service/dirty-words/default/check").c("text", str).g();
            HashMap map = new HashMap();
            map.put(NewRelicConstants.ANALYTICS_FLOW, NewRelicConstants.ANALYTICS_CHECKOUT);
            map.put(NewRelicConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
            this.crashHelper.trackTimedActionStart(NewRelicConstants.ANALYTICS_DIRTY_WORD_CHECK, map);
            e0 e0VarI = null;
            try {
                e = null;
                e0VarI = dVarY.i();
            } catch (IOException e) {
                e = e;
            }
            int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
            List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
            map.put(NewRelicConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
            if (!d.a(conversationIdHeader)) {
                map.put(NewRelicConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
            }
            this.crashHelper.trackTimedActionUpdate(NewRelicConstants.ANALYTICS_DIRTY_WORD_CHECK, map);
            if (e != null) {
                throw e;
            }
            DirtyWordCheckResponse dirtyWordCheckResponse = (DirtyWordCheckResponse) e0VarI.c();
            if (dirtyWordCheckResponse != null) {
                return dirtyWordCheckResponse.dirtyWordFound;
            }
            throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(e0VarI.d())));
        } catch (Exception unused) {
            return false;
        }
    }
}
