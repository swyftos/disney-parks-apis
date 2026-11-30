package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIHotelBenefitItem extends UINonStandardFastPassItem {
    @Override // com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem, com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.HOTEL_BENEFIT_VIEW_TYPE;
    }
}
