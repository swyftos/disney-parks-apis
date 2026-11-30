package com.disney.wdpro.ticket_sales_base_lib.business.httpclient;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AppIdentifierInterceptor implements e0 {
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

    public void intercept(d0<?> d0Var) {
        if (y.b(this.appIdentifier)) {
            return;
        }
        d0Var.k(APP_VERSION_HEADER_KEY, this.appIdentifier);
    }
}
