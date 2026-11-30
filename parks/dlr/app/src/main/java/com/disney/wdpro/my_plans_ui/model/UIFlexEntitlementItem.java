package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIFlexEntitlementItem extends UILineEntitlementItem implements g {
    @Override // com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        return super.equals(obj) && this.kind == ((UIFlexEntitlementItem) obj).kind;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return isParkReservation() ? 4 : 8;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 11;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.FLEX_ENTITLEMENT_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{this.kind});
    }
}
