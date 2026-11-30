package com.disney.wdpro.ticketsandpasses.service.util;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ResponseUtils {
    private static final int DEFAULT_STATUS_CODE = 0;

    public static List getConversationIdHeader(f0 f0Var, IOException iOException) {
        Map headers;
        if (f0Var != null) {
            return f0Var.a(TicketAndPassesServiceConstants.X_CONVERSATION_ID);
        }
        if (!(iOException instanceof j0) || (headers = ((j0) iOException).getHeaders()) == null) {
            return null;
        }
        return (List) headers.get(TicketAndPassesServiceConstants.X_CONVERSATION_ID);
    }

    public static int getStatusCode(f0 f0Var, IOException iOException) {
        if (f0Var != null) {
            return f0Var.d();
        }
        if (iOException instanceof j0) {
            return ((j0) iOException).getStatusCode();
        }
        return 0;
    }
}
