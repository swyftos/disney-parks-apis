package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class NonBookableTransformer extends ItineraryItemTransformer<NonBookableItem, UINonBookableItem> {
    public NonBookableTransformer(Class<? extends UINonBookableItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIItineraryItem transform(NonBookableItem nonBookableItem, int i) {
        UINonBookableItem uINonBookableItem = null;
        if (nonBookableItem == null) {
            return null;
        }
        try {
            UINonBookableItem uINonBookableItemNewInstance = getClassTarget().newInstance();
            try {
                uINonBookableItemNewInstance.setId(nonBookableItem.getId());
                uINonBookableItemNewInstance.setFacilityId(nonBookableItem.getFacilityId());
                uINonBookableItemNewInstance.setName(nonBookableItem.getEntitlementName());
                uINonBookableItemNewInstance.setType(nonBookableItem.getType());
                uINonBookableItemNewInstance.setSubType(nonBookableItem.getSubType());
                uINonBookableItemNewInstance.setManageable(nonBookableItem.isManageable());
                uINonBookableItemNewInstance.setStartDate(nonBookableItem.getStartDateTime());
                uINonBookableItemNewInstance.setEndDate(nonBookableItem.getEndDateTime());
                uINonBookableItemNewInstance.setGuestNumber(nonBookableItem.getParticipantGuests().size());
                uINonBookableItemNewInstance.setPark(nonBookableItem.getLocation());
                uINonBookableItemNewInstance.setLand(nonBookableItem.getLand());
                uINonBookableItemNewInstance.setAvatarURL(nonBookableItem.getFacilityAvatarUrl());
                uINonBookableItemNewInstance.setItineraryItem(nonBookableItem);
                uINonBookableItemNewInstance.setCardType(i);
                return uINonBookableItemNewInstance;
            } catch (IllegalAccessException unused) {
                uINonBookableItem = uINonBookableItemNewInstance;
                getClassTarget().getName();
                return uINonBookableItem;
            } catch (InstantiationException unused2) {
                uINonBookableItem = uINonBookableItemNewInstance;
                getClassTarget().getName();
                return uINonBookableItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
