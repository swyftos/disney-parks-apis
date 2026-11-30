package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIHotelBenefitItem;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class HotelBenefitItemTransformer extends ItineraryItemTransformer<ResortHotelBenefitItem, UIHotelBenefitItem> {
    public HotelBenefitItemTransformer(Class<? extends UIHotelBenefitItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIHotelBenefitItem transform(ResortHotelBenefitItem resortHotelBenefitItem, int i) {
        UIHotelBenefitItem uIHotelBenefitItem = null;
        if (resortHotelBenefitItem == null) {
            return null;
        }
        try {
            UIHotelBenefitItem uIHotelBenefitItemNewInstance = getClassTarget().newInstance();
            try {
                uIHotelBenefitItemNewInstance.setKind(resortHotelBenefitItem.getKind());
                uIHotelBenefitItemNewInstance.setId(resortHotelBenefitItem.getId());
                uIHotelBenefitItemNewInstance.setFacilityId(resortHotelBenefitItem.getFacilityId());
                uIHotelBenefitItemNewInstance.setName(resortHotelBenefitItem.getFacilityName());
                uIHotelBenefitItemNewInstance.setType(resortHotelBenefitItem.getType());
                uIHotelBenefitItemNewInstance.setSubType(FastPassSubtype.NON_STANDARD);
                uIHotelBenefitItemNewInstance.setReservationType(resortHotelBenefitItem.getReservationType());
                uIHotelBenefitItemNewInstance.setMultiDay(Boolean.valueOf(resortHotelBenefitItem.hasMultiDay()));
                uIHotelBenefitItemNewInstance.setAllDay(resortHotelBenefitItem.isAllDay());
                uIHotelBenefitItemNewInstance.setStartDate(resortHotelBenefitItem.getStartDateTime());
                uIHotelBenefitItemNewInstance.setEndDate(resortHotelBenefitItem.getEndDateTime());
                uIHotelBenefitItemNewInstance.setGuestNumber(resortHotelBenefitItem.getGuestsWithRedemptionsRemaining());
                uIHotelBenefitItemNewInstance.setAvatarURL(resortHotelBenefitItem.getFacilityAvatarUrl());
                uIHotelBenefitItemNewInstance.setPark(resortHotelBenefitItem.getLocation());
                uIHotelBenefitItemNewInstance.setLand(resortHotelBenefitItem.getLand());
                uIHotelBenefitItemNewInstance.setItineraryItem(resortHotelBenefitItem);
                uIHotelBenefitItemNewInstance.setHasMultipleExperiences(resortHotelBenefitItem.hasMultipleExperiences());
                uIHotelBenefitItemNewInstance.setHasMultipleParks(resortHotelBenefitItem.hasMultipleParks());
                uIHotelBenefitItemNewInstance.setHasMultipleLocations(resortHotelBenefitItem.hasMultipleLocations());
                uIHotelBenefitItemNewInstance.setCardType(i);
                return uIHotelBenefitItemNewInstance;
            } catch (IllegalAccessException | InstantiationException unused) {
                uIHotelBenefitItem = uIHotelBenefitItemNewInstance;
                getClassTarget().getName();
                return uIHotelBenefitItem;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
        }
    }
}
