package com.disney.wdpro.bookingservices.utils;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public class ResponseUtils {
    private static final int DEFAULT_STATUS_CODE = 0;

    private ResponseUtils() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static List getConversationIdHeader(e0 e0Var, IOException iOException) {
        Map headers;
        if (e0Var != null) {
            return e0Var.a(CheckoutConstants.X_CONVERSATION_ID);
        }
        if (!(iOException instanceof i0) || (headers = ((i0) iOException).getHeaders()) == null) {
            return null;
        }
        return (List) headers.get(CheckoutConstants.X_CONVERSATION_ID);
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
