package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UINonBookableQSRItem extends UINonBookableItem implements g {
    private boolean mobileOrderAvailable;

    @Override // com.disney.wdpro.my_plans_ui.model.UINonBookableItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return 3;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UINonBookableItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 8;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UINonBookableItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.NON_BOOKABLE_QSR_VIEW_TYPE;
    }

    public boolean isMobileOrderAvailable() {
        return this.mobileOrderAvailable;
    }

    public void setMobileOrderAvailable(boolean z) {
        this.mobileOrderAvailable = z;
    }
}
