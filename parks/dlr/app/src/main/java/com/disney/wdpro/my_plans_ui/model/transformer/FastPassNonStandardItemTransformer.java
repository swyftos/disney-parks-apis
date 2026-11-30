package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class FastPassNonStandardItemTransformer extends ItineraryItemTransformer<FastPassItem, UINonStandardFastPassItem> {
    public FastPassNonStandardItemTransformer(Class<? extends UINonStandardFastPassItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIItineraryItem transform(FastPassItem fastPassItem, int i) {
        UINonStandardFastPassItem uINonStandardFastPassItem = null;
        if (fastPassItem == null) {
            return null;
        }
        try {
            UINonStandardFastPassItem uINonStandardFastPassItemNewInstance = getClassTarget().newInstance();
            try {
                uINonStandardFastPassItemNewInstance.setKind(fastPassItem.getKind());
                uINonStandardFastPassItemNewInstance.setId(fastPassItem.getId());
                uINonStandardFastPassItemNewInstance.setFacilityId(fastPassItem.getFacilityId());
                uINonStandardFastPassItemNewInstance.setName(fastPassItem.getFacilityName());
                uINonStandardFastPassItemNewInstance.setType(fastPassItem.getType());
                uINonStandardFastPassItemNewInstance.setSubType(fastPassItem.getSubType());
                uINonStandardFastPassItemNewInstance.setReservationType(fastPassItem.getReservationType());
                uINonStandardFastPassItemNewInstance.setMultiDay(Boolean.valueOf(fastPassItem.hasMultiDay()));
                uINonStandardFastPassItemNewInstance.setAllDay(fastPassItem.isAllDay());
                uINonStandardFastPassItemNewInstance.setStartDate(fastPassItem.getStartDateTime());
                uINonStandardFastPassItemNewInstance.setEndDate(fastPassItem.getEndDateTime());
                uINonStandardFastPassItemNewInstance.setGuestNumber(fastPassItem.getGuestsWithRedemptionsRemaining());
                uINonStandardFastPassItemNewInstance.setAvatarURL(fastPassItem.getFacilityAvatarUrl());
                uINonStandardFastPassItemNewInstance.setPark(fastPassItem.getLocation());
                uINonStandardFastPassItemNewInstance.setLand(fastPassItem.getLand());
                uINonStandardFastPassItemNewInstance.setItineraryItem(fastPassItem);
                uINonStandardFastPassItemNewInstance.setHasMultipleExperiences(fastPassItem.hasMultipleExperiences());
                uINonStandardFastPassItemNewInstance.setHasMultipleParks(fastPassItem.hasMultipleParks());
                uINonStandardFastPassItemNewInstance.setHasMultipleLocations(fastPassItem.hasMultipleLocations());
                uINonStandardFastPassItemNewInstance.setCardType(i);
                return uINonStandardFastPassItemNewInstance;
            } catch (IllegalAccessException unused) {
                uINonStandardFastPassItem = uINonStandardFastPassItemNewInstance;
                getClassTarget().getName();
                return uINonStandardFastPassItem;
            } catch (InstantiationException unused2) {
                uINonStandardFastPassItem = uINonStandardFastPassItemNewInstance;
                getClassTarget().getName();
                return uINonStandardFastPassItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
