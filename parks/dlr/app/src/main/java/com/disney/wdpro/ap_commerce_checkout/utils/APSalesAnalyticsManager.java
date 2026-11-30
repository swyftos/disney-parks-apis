package com.disney.wdpro.ap_commerce_checkout.utils;

import com.disney.wdpro.base_sales_ui_lib.utils.AnalyticsManager;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class APSalesAnalyticsManager extends AnalyticsManager {
    public String getConfirmationNextAction() {
        return "TktsAndPass";
    }

    public String getConfirmationState() {
        return "tools/ticketsandpasses/apsales/confirmation";
    }

    public String getOrderSummaryState() {
        return "tools/ticketsandpasses/apsales/confirmandpurchase";
    }

    public String getPurchaseAction() {
        return "Purchase";
    }

    public String getViewAndSignAgreementState() {
        return "tools/ticketsandpasses/apsales/confirmandpurchase/agreement";
    }
}
