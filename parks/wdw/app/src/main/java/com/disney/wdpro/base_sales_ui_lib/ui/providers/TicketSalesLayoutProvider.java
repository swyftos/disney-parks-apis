package com.disney.wdpro.base_sales_ui_lib.ui.providers;

import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.google.common.base.s;
import com.google.common.collect.t1;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public class TicketSalesLayoutProvider {
    private static final int DLR_MAX_NUMBER_OF_TICKETS_SUPPORTED = 15;
    private static final int WDW_MAX_NUMBER_OF_TICKETS_SUPPORTED = 20;
    private static Map<WebStoreId, Boolean> brickBackClickMap = createBackBrickClickableMap();
    private static Map<WebStoreId, Integer> brickLayoutIdMap = createBrickLayoutIdMap();
    private static Map<WebStoreId, Integer> maxTicketSupportedContainerMap = createMaxTicketSupportedContainerMap();
    private final WebStoreId webStoreId;

    public TicketSalesLayoutProvider(WebStoreId webStoreId) {
        this.webStoreId = (WebStoreId) s.t(webStoreId, "webStoreId == null");
    }

    private static Map<WebStoreId, Boolean> createBackBrickClickableMap() {
        EnumMap enumMapS = t1.s(WebStoreId.class);
        WebStoreId webStoreId = WebStoreId.DLR_MOBILE;
        Boolean bool = Boolean.TRUE;
        enumMapS.put(webStoreId, bool);
        enumMapS.put(WebStoreId.WDW_MOBILE, bool);
        if (WebStoreId.values().length == enumMapS.size()) {
            return enumMapS;
        }
        throw new IllegalStateException("Not all webstores are mapped for back brick clickable");
    }

    private static Map<WebStoreId, Integer> createBrickLayoutIdMap() {
        EnumMap enumMapS = t1.s(WebStoreId.class);
        enumMapS.put(WebStoreId.DLR_MOBILE, Integer.valueOf(R.layout.ticket_sales_option_list_item));
        enumMapS.put(WebStoreId.WDW_MOBILE, Integer.valueOf(R.layout.ticket_sales_option_list_item));
        if (WebStoreId.values().length == enumMapS.size()) {
            return enumMapS;
        }
        throw new IllegalStateException("Not all web stores are mapped for brick layout id");
    }

    private static Map<WebStoreId, Integer> createMaxTicketSupportedContainerMap() {
        EnumMap enumMapS = t1.s(WebStoreId.class);
        enumMapS.put(WebStoreId.DLR_MOBILE, Integer.valueOf(DLR_MAX_NUMBER_OF_TICKETS_SUPPORTED));
        enumMapS.put(WebStoreId.WDW_MOBILE, Integer.valueOf(WDW_MAX_NUMBER_OF_TICKETS_SUPPORTED));
        if (WebStoreId.values().length == enumMapS.size()) {
            return enumMapS;
        }
        throw new IllegalStateException("Not all webstores are mapped for max ticket supported.");
    }

    public Integer getBrickListItemLayoutID() {
        return brickLayoutIdMap.get(this.webStoreId);
    }

    public int getMaxNumberOfTicketsSupported() {
        return maxTicketSupportedContainerMap.get(this.webStoreId).intValue();
    }

    public boolean isBackBrickClickable() {
        return brickBackClickMap.get(this.webStoreId).booleanValue();
    }
}
