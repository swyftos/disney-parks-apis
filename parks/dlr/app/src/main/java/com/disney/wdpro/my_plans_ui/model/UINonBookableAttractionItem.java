package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UINonBookableAttractionItem extends UINonBookableItem {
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
        return RecyclerViewConstants.NON_BOOKABLE_ATTRACTION_VIEW_TYPE;
    }
}
