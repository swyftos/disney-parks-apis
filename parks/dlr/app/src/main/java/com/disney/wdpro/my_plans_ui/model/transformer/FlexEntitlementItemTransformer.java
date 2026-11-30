package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIFlexEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class FlexEntitlementItemTransformer extends ItineraryItemTransformer<FlexEntitlementItem, UIFlexEntitlementItem> {
    public FlexEntitlementItemTransformer(Class<? extends UIFlexEntitlementItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIFlexEntitlementItem transform(FlexEntitlementItem flexEntitlementItem, int i) {
        UIFlexEntitlementItem uIFlexEntitlementItem = null;
        if (flexEntitlementItem == null) {
            return null;
        }
        try {
            UIFlexEntitlementItem uIFlexEntitlementItemNewInstance = getClassTarget().newInstance();
            try {
                uIFlexEntitlementItemNewInstance.setId(flexEntitlementItem.getId());
                uIFlexEntitlementItemNewInstance.setFacilityId(flexEntitlementItem.getFacilityId());
                uIFlexEntitlementItemNewInstance.setName(flexEntitlementItem.getFacilityName());
                uIFlexEntitlementItemNewInstance.setType(flexEntitlementItem.getType());
                uIFlexEntitlementItemNewInstance.setKind(flexEntitlementItem.getKind());
                uIFlexEntitlementItemNewInstance.setReservationType(flexEntitlementItem.getReservationType());
                uIFlexEntitlementItemNewInstance.setMultiDay(Boolean.valueOf(flexEntitlementItem.hasMultiDay()));
                uIFlexEntitlementItemNewInstance.setStartDate(flexEntitlementItem.getStartDateTime());
                uIFlexEntitlementItemNewInstance.setEndDate(flexEntitlementItem.getEndDateTime());
                uIFlexEntitlementItemNewInstance.setGuestNumber(flexEntitlementItem.getGuests().size());
                uIFlexEntitlementItemNewInstance.setAvatarURL(flexEntitlementItem.getFacilityAvatarUrl());
                uIFlexEntitlementItemNewInstance.setPark(flexEntitlementItem.getLocation());
                uIFlexEntitlementItemNewInstance.setLand(flexEntitlementItem.getLand());
                uIFlexEntitlementItemNewInstance.setItineraryItem(flexEntitlementItem);
                uIFlexEntitlementItemNewInstance.setCardType(i);
                return uIFlexEntitlementItemNewInstance;
            } catch (IllegalAccessException | InstantiationException unused) {
                uIFlexEntitlementItem = uIFlexEntitlementItemNewInstance;
                getClassTarget().getName();
                return uIFlexEntitlementItem;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
        }
    }
}
