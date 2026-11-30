package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class NonBookableQSRTransformer extends ItineraryItemTransformer<NonBookableItem, UINonBookableQSRItem> {
    public NonBookableQSRTransformer(Class<? extends UINonBookableQSRItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIItineraryItem transform(NonBookableItem nonBookableItem, int i) {
        UINonBookableQSRItem uINonBookableQSRItem = null;
        if (nonBookableItem == null) {
            return null;
        }
        try {
            UINonBookableQSRItem uINonBookableQSRItemNewInstance = getClassTarget().newInstance();
            try {
                uINonBookableQSRItemNewInstance.setId(nonBookableItem.getId());
                uINonBookableQSRItemNewInstance.setFacilityId(nonBookableItem.getFacilityId());
                uINonBookableQSRItemNewInstance.setName(nonBookableItem.getEntitlementName());
                uINonBookableQSRItemNewInstance.setType(nonBookableItem.getType());
                uINonBookableQSRItemNewInstance.setSubType(nonBookableItem.getSubType());
                uINonBookableQSRItemNewInstance.setManageable(nonBookableItem.isManageable());
                uINonBookableQSRItemNewInstance.setMobileOrderAvailable(nonBookableItem.isMobileOrderAvailable());
                uINonBookableQSRItemNewInstance.setStartDate(nonBookableItem.getStartDateTime());
                uINonBookableQSRItemNewInstance.setEndDate(nonBookableItem.getEndDateTime());
                uINonBookableQSRItemNewInstance.setGuestNumber(nonBookableItem.getParticipantGuests().size());
                uINonBookableQSRItemNewInstance.setPark(nonBookableItem.getLocation());
                uINonBookableQSRItemNewInstance.setLand(nonBookableItem.getLand());
                uINonBookableQSRItemNewInstance.setAvatarURL(nonBookableItem.getFacilityAvatarUrl());
                uINonBookableQSRItemNewInstance.setItineraryItem(nonBookableItem);
                uINonBookableQSRItemNewInstance.setCardType(i);
                return uINonBookableQSRItemNewInstance;
            } catch (IllegalAccessException unused) {
                uINonBookableQSRItem = uINonBookableQSRItemNewInstance;
                getClassTarget().getName();
                return uINonBookableQSRItem;
            } catch (InstantiationException unused2) {
                uINonBookableQSRItem = uINonBookableQSRItemNewInstance;
                getClassTarget().getName();
                return uINonBookableQSRItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
