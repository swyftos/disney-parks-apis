package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class FastPassStandardItemTransformer extends ItineraryItemTransformer<FastPassItem, UIFastPassItem> {
    public FastPassStandardItemTransformer(Class<? extends UIFastPassItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIFastPassItem transform(FastPassItem fastPassItem, int i) {
        UIFastPassItem uIFastPassItem = null;
        if (fastPassItem == null) {
            return null;
        }
        try {
            UIFastPassItem uIFastPassItemNewInstance = getClassTarget().newInstance();
            try {
                uIFastPassItemNewInstance.setKind(fastPassItem.getKind());
                uIFastPassItemNewInstance.setId(fastPassItem.getId());
                uIFastPassItemNewInstance.setFacilityId(fastPassItem.getFacilityId());
                uIFastPassItemNewInstance.setName(fastPassItem.getFacilityName());
                uIFastPassItemNewInstance.setType(fastPassItem.getType());
                uIFastPassItemNewInstance.setSubType(fastPassItem.getSubType());
                uIFastPassItemNewInstance.setReservationType(fastPassItem.getReservationType());
                uIFastPassItemNewInstance.setMultiDay(Boolean.valueOf(fastPassItem.hasMultiDay()));
                uIFastPassItemNewInstance.setStartDate(fastPassItem.getStartDateTime());
                uIFastPassItemNewInstance.setEndDate(fastPassItem.getEndDateTime());
                uIFastPassItemNewInstance.setGuestNumber(fastPassItem.getGuestsWithRedemptionsRemaining());
                uIFastPassItemNewInstance.setAvatarURL(fastPassItem.getFacilityAvatarUrl());
                uIFastPassItemNewInstance.setPark(fastPassItem.getLocation());
                uIFastPassItemNewInstance.setLand(fastPassItem.getLand());
                uIFastPassItemNewInstance.setItineraryItem(fastPassItem);
                uIFastPassItemNewInstance.setCardType(i);
                return uIFastPassItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIFastPassItem = uIFastPassItemNewInstance;
                getClassTarget().getName();
                return uIFastPassItem;
            } catch (InstantiationException unused2) {
                uIFastPassItem = uIFastPassItemNewInstance;
                getClassTarget().getName();
                return uIFastPassItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
