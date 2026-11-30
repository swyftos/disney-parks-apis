package com.disney.wdpro.ticket_sales_booking_lib.business.utils;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class ResponseUtils {
    private static final int DEFAULT_STATUS_CODE = 0;

    private ResponseUtils() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static List getConversationIdHeader(f0 f0Var, IOException iOException) {
        Map headers;
        if (f0Var != null) {
            return f0Var.a(NewRelicConstants.X_CONVERSATION_ID);
        }
        if (!(iOException instanceof j0) || (headers = ((j0) iOException).getHeaders()) == null) {
            return null;
        }
        return (List) headers.get(NewRelicConstants.X_CONVERSATION_ID);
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
