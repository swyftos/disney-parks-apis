package com.disney.wdpro.ticket_sales_base_lib.business.httpclient;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes20.dex */
public class AppIdentifierInterceptor implements d0 {
    private static final String APP_VERSION_HEADER_KEY = "appVersion";
    private static final String WDW_STRING = "WDW-MDX-ANDROID-%s";
    private String appIdentifier;

    public AppIdentifierInterceptor(String str, WebStoreId webStoreId) {
        this.appIdentifier = null;
        if (!WebStoreId.WDW_MOBILE.equals(webStoreId) || y.b(str)) {
            return;
        }
        this.appIdentifier = String.format(WDW_STRING, str);
    }

    public void intercept(c0<?> c0Var) {
        if (y.b(this.appIdentifier)) {
            return;
        }
        c0Var.k(APP_VERSION_HEADER_KEY, this.appIdentifier);
    }
}
