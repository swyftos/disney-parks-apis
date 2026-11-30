package com.disney.wdpro.itinerary_cache.model.wrapper;

import com.disney.wdpro.itinerary_cache.model.entity.FlexEntitlementItemEntity;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class FlexEntitlementItemWrapper extends ItineraryFacilityItemWrapper {
    private FlexEntitlementItemEntity flexItem;

    public FlexEntitlementItemEntity getFlexItem() {
        return this.flexItem;
    }

    public void setFlexItem(FlexEntitlementItemEntity flexEntitlementItemEntity) {
        this.flexItem = flexEntitlementItemEntity;
    }
}
