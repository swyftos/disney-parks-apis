package com.disney.wdpro.general_ticket_sales_ui.utils;

import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.base_sales_ui_lib.utils.AnalyticsManager;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class EntitlementUpgradeAnalyticsManager extends AnalyticsManager {

    /* JADX INFO: renamed from: com.disney.wdpro.general_ticket_sales_ui.utils.EntitlementUpgradeAnalyticsManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$EntitlementType;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$EntitlementType = iArr;
            try {
                iArr[EntitlementType.THEME_PARK_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$EntitlementType[EntitlementType.ANNUAL_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public String getConfirmationNextAction() {
        return "MakeFPSelection";
    }

    public String getConfirmationState() {
        return "commerce/digitalbundle/confirmation";
    }

    public String getOrderSummaryState() {
        return "commerce/digitalbundle/confirmandpurchase";
    }

    public String getPurchaseAction() {
        return "digitalbundle.purchase";
    }

    public String getViewAndSignAgreementState() {
        return null;
    }

    public Map<String, String> populateOrderSummaryTrackStateContext(SelectedTicketProducts selectedTicketProducts, List<TicketUpgradeEntitlement> list, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, String str) {
        int i = 0;
        s.e(selectedTicketProducts != null, "Selected ticket products cannot be null.");
        s.e(list != null, "Entitlements cannot be null.");
        Map<String, String> mapPopulateOrderSummaryTrackStateContext = super.populateOrderSummaryTrackStateContext(selectedTicketProducts, list, ticketSalesAnalyticsHelper, str);
        Iterator<TicketUpgradeEntitlement> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$EntitlementType[it.next().getEntitlementType().ordinal()];
            if (i3 == 1) {
                i2++;
            } else if (i3 == 2) {
                i++;
            }
        }
        mapPopulateOrderSummaryTrackStateContext.put("total.passes", String.valueOf(i));
        mapPopulateOrderSummaryTrackStateContext.put("total.tickets", String.valueOf(i2));
        return mapPopulateOrderSummaryTrackStateContext;
    }
}
