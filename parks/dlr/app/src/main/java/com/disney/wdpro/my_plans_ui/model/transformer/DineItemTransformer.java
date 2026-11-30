package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.service.model.dining.DiningItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class DineItemTransformer extends ItineraryItemTransformer<DiningItem, UIDiningItem> {
    public DineItemTransformer(Class<? extends UIDiningItem> cls) {
        super(cls);
    }

    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIDiningItem transform(DiningItem diningItem, int i) {
        UIDiningItem uIDiningItem = null;
        if (diningItem == null) {
            return null;
        }
        int iMax = Math.max(diningItem.getPartyMix() == null ? 0 : diningItem.getPartyMix().getNumberOfGuests(), diningItem.getParticipantGuests() != null ? diningItem.getParticipantGuests().size() : 0);
        try {
            UIDiningItem uIDiningItemNewInstance = getClassTarget().newInstance();
            try {
                uIDiningItemNewInstance.setId(diningItem.getId());
                uIDiningItemNewInstance.setType(diningItem.getType());
                uIDiningItemNewInstance.setFacilityId(diningItem.getFacilityId());
                uIDiningItemNewInstance.setName(diningItem.getFacilityName());
                uIDiningItemNewInstance.setStartDate(diningItem.getStartDateTime());
                uIDiningItemNewInstance.setPark(diningItem.getLocation());
                uIDiningItemNewInstance.setLand(diningItem.getLand());
                uIDiningItemNewInstance.setGuestNumber(iMax);
                uIDiningItemNewInstance.setAvatarURL(diningItem.getFacilityAvatarUrl());
                uIDiningItemNewInstance.setMealPeriod(diningItem.getMealPeriod());
                uIDiningItemNewInstance.setItineraryItem(diningItem);
                uIDiningItemNewInstance.setCardType(i);
                uIDiningItemNewInstance.setDiningAsset(diningItem.getDiningAsset());
                return uIDiningItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIDiningItem = uIDiningItemNewInstance;
                getClassTarget().getName();
                return uIDiningItem;
            } catch (InstantiationException unused2) {
                uIDiningItem = uIDiningItemNewInstance;
                getClassTarget().getName();
                return uIDiningItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
