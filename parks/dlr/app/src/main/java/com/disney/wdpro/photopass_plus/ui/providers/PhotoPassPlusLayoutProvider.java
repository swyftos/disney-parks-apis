package com.disney.wdpro.photopass_plus.ui.providers;

import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.google.common.collect.q1;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassPlusLayoutProvider extends TicketSalesLayoutProvider {
    private static Map<WebStoreId, Integer> brickLayoutIdMap = createBrickLayoutIdMap();
    private final WebStoreId webStoreId;

    public PhotoPassPlusLayoutProvider(WebStoreId webStoreId) {
        super(webStoreId);
        this.webStoreId = webStoreId;
    }

    private static Map<WebStoreId, Integer> createBrickLayoutIdMap() {
        EnumMap enumMapS = q1.s(WebStoreId.class);
        enumMapS.put(WebStoreId.DLR_MOBILE, Integer.valueOf(R.layout.ppp_option_list_item));
        enumMapS.put(WebStoreId.WDW_MOBILE, Integer.valueOf(R.layout.ppp_option_list_item));
        if (WebStoreId.values().length == enumMapS.size()) {
            return enumMapS;
        }
        throw new IllegalStateException("Not all web stores are mapped for brick layout id");
    }

    public Integer getBrickListItemLayoutID() {
        return brickLayoutIdMap.get(this.webStoreId);
    }
}
