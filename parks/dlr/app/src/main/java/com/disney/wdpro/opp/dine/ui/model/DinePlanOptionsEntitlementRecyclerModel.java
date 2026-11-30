package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryCouponUserSelection;
import com.disney.wdpro.opp.dine.dine_plan_options.model.DinePlanOptionWrapper;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanOptionsEntitlementRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final List<DinePlanOptionWrapper> dinePlanOptions;
    private final CartEntryCouponUserSelection selectedCoupon;
    private final String title;

    public DinePlanOptionsEntitlementRecyclerModel(String str, CartEntryCouponUserSelection cartEntryCouponUserSelection, List<DinePlanOptionWrapper> list) {
        this.title = str;
        this.selectedCoupon = cartEntryCouponUserSelection;
        this.dinePlanOptions = list;
    }

    public List<DinePlanOptionWrapper> getDinePlanOptions() {
        return this.dinePlanOptions;
    }

    public CartEntryCouponUserSelection getSelectedCoupon() {
        return this.selectedCoupon;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.DINE_PLAN_OPTIONS_ITEM_VIEW_TYPE;
    }
}
