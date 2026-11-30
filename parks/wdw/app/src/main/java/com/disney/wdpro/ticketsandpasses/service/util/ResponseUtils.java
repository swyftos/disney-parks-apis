package com.disney.wdpro.ticketsandpasses.service.util;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes29.dex */
public class ResponseUtils {
    private static final int DEFAULT_STATUS_CODE = 0;

    public static List getConversationIdHeader(e0 e0Var, IOException iOException) {
        Map headers;
        if (e0Var != null) {
            return e0Var.a(TicketAndPassesServiceConstants.X_CONVERSATION_ID);
        }
        if (!(iOException instanceof i0) || (headers = ((i0) iOException).getHeaders()) == null) {
            return null;
        }
        return (List) headers.get(TicketAndPassesServiceConstants.X_CONVERSATION_ID);
    }

    public static int getStatusCode(e0 e0Var, IOException iOException) {
        if (e0Var != null) {
            return e0Var.d();
        }
        if (iOException instanceof i0) {
            return ((i0) iOException).getStatusCode();
        }
        return 0;
    }
}
