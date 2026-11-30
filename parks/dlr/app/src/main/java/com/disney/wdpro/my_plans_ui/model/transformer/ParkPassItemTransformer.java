package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class ParkPassItemTransformer extends ItineraryItemTransformer<FastPassItem, UIParkPassItem> {
    public ParkPassItemTransformer(Class<? extends UIParkPassItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIItineraryItem transform(FastPassItem fastPassItem, int i) {
        UIParkPassItem uIParkPassItem = null;
        if (fastPassItem == null) {
            return null;
        }
        try {
            UIParkPassItem uIParkPassItemNewInstance = getClassTarget().newInstance();
            try {
                uIParkPassItemNewInstance.setId(fastPassItem.getId());
                uIParkPassItemNewInstance.setFacilityId(fastPassItem.getFacilityId());
                uIParkPassItemNewInstance.setName(fastPassItem.getFacilityName());
                uIParkPassItemNewInstance.setType(fastPassItem.getType());
                uIParkPassItemNewInstance.setSubType(fastPassItem.getSubType());
                uIParkPassItemNewInstance.setReservationType(fastPassItem.getReservationType());
                uIParkPassItemNewInstance.setOverrideTimes(fastPassItem.hasOverrideTimes());
                uIParkPassItemNewInstance.setMultiDay(Boolean.valueOf(fastPassItem.hasMultiDay()));
                uIParkPassItemNewInstance.setAllDay(fastPassItem.isAllDay());
                uIParkPassItemNewInstance.setStartDate(fastPassItem.getStartDateTime());
                uIParkPassItemNewInstance.setEndDate(fastPassItem.getEndDateTime());
                uIParkPassItemNewInstance.setGuestNumber(fastPassItem.getGuestsWithRedemptionsRemaining());
                uIParkPassItemNewInstance.setAvatarURL(fastPassItem.getFacilityAvatarUrl());
                uIParkPassItemNewInstance.setPark(fastPassItem.getLocation());
                uIParkPassItemNewInstance.setLand(fastPassItem.getLand());
                uIParkPassItemNewInstance.setItineraryItem(fastPassItem);
                uIParkPassItemNewInstance.setCardType(i);
                uIParkPassItemNewInstance.setSlot(fastPassItem.getSlot());
                return uIParkPassItemNewInstance;
            } catch (IllegalAccessException | InstantiationException unused) {
                uIParkPassItem = uIParkPassItemNewInstance;
                getClassTarget().getName();
                return uIParkPassItem;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
        }
    }
}
