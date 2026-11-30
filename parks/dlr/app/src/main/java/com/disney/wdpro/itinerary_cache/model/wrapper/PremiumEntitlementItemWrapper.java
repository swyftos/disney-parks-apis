package com.disney.wdpro.itinerary_cache.model.wrapper;

import com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class PremiumEntitlementItemWrapper extends ItineraryFacilityItemWrapper {
    private PremiumEntitlementItemEntity premiumItem;

    public PremiumEntitlementItemEntity getPremiumItem() {
        return this.premiumItem;
    }

    public void setPremiumItem(PremiumEntitlementItemEntity premiumEntitlementItemEntity) {
        this.premiumItem = premiumEntitlementItemEntity;
    }
}
