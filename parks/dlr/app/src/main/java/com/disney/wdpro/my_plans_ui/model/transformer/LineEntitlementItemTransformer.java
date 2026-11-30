package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class LineEntitlementItemTransformer extends ItineraryItemTransformer<LineEntitlementItem, UILineEntitlementItem> {
    public LineEntitlementItemTransformer(Class<? extends UILineEntitlementItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UILineEntitlementItem transform(LineEntitlementItem lineEntitlementItem, int i) {
        UILineEntitlementItem uILineEntitlementItem = null;
        if (lineEntitlementItem == null) {
            return null;
        }
        try {
            UILineEntitlementItem uILineEntitlementItemNewInstance = getClassTarget().newInstance();
            try {
                uILineEntitlementItemNewInstance.setId(lineEntitlementItem.getId());
                uILineEntitlementItemNewInstance.setFacilityId(lineEntitlementItem.getFacilityId());
                uILineEntitlementItemNewInstance.setName(lineEntitlementItem.getFacilityName());
                uILineEntitlementItemNewInstance.setType(lineEntitlementItem.getType());
                uILineEntitlementItemNewInstance.setKind(lineEntitlementItem.getKind());
                uILineEntitlementItemNewInstance.setReservationType(lineEntitlementItem.getReservationType());
                uILineEntitlementItemNewInstance.setMultiDay(Boolean.valueOf(lineEntitlementItem.hasMultiDay()));
                uILineEntitlementItemNewInstance.setStartDate(lineEntitlementItem.getStartDateTime());
                uILineEntitlementItemNewInstance.setEndDate(lineEntitlementItem.getEndDateTime());
                uILineEntitlementItemNewInstance.setGuestNumber(lineEntitlementItem.getGuests().size());
                uILineEntitlementItemNewInstance.setAvatarURL(lineEntitlementItem.getFacilityAvatarUrl());
                uILineEntitlementItemNewInstance.setPark(lineEntitlementItem.getLocation());
                uILineEntitlementItemNewInstance.setLand(lineEntitlementItem.getLand());
                uILineEntitlementItemNewInstance.setItineraryItem(lineEntitlementItem);
                uILineEntitlementItemNewInstance.setCardType(i);
                return uILineEntitlementItemNewInstance;
            } catch (IllegalAccessException unused) {
                uILineEntitlementItem = uILineEntitlementItemNewInstance;
                getClassTarget().getName();
                return uILineEntitlementItem;
            } catch (InstantiationException unused2) {
                uILineEntitlementItem = uILineEntitlementItemNewInstance;
                getClassTarget().getName();
                return uILineEntitlementItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
