package com.disney.wdpro.secommerce.analytics.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import java.math.BigDecimal;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventsBaseAnalyticsManager {
    protected k analyticsHelper;
    private String callingPageName;
    private String pageStem;

    public SpecialEventsBaseAnalyticsManager(k kVar, String str, String str2) {
        this.analyticsHelper = kVar;
        this.pageStem = str;
        this.callingPageName = str2;
    }

    protected String buildProductStringBasic() {
        return SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_TIX + "SpecialEvents" + SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON + 1 + SpecialEventCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON + BigDecimal.ZERO;
    }

    protected String getCallingPageName() {
        return this.callingPageName;
    }

    protected String getPageStem() {
        return this.pageStem;
    }
}
