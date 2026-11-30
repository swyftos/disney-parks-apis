package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class FDSItemTransformer extends ItineraryItemTransformer<FDSItem, UIFDSItem> {
    public FDSItemTransformer(Class<? extends UIFDSItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIFDSItem transform(FDSItem fDSItem, int i) {
        UIFDSItem uIFDSItem = null;
        if (fDSItem == null) {
            return null;
        }
        try {
            UIFDSItem uIFDSItemNewInstance = getClassTarget().newInstance();
            try {
                uIFDSItemNewInstance.setId(fDSItem.getId());
                uIFDSItemNewInstance.setFacilityId(fDSItem.getFacilityId());
                uIFDSItemNewInstance.setName(fDSItem.getFacilityName());
                uIFDSItemNewInstance.setType(fDSItem.getType());
                uIFDSItemNewInstance.setKind(fDSItem.getKind());
                uIFDSItemNewInstance.setReservationType(fDSItem.getReservationType());
                uIFDSItemNewInstance.setStartDate(fDSItem.getStartDateTime());
                uIFDSItemNewInstance.setEndDate(fDSItem.getEndDateTime());
                uIFDSItemNewInstance.setGuestNumber(fDSItem.getGuestsWithRedemptionsRemaining());
                uIFDSItemNewInstance.setAvatarURL(fDSItem.getFacilityAvatarUrl());
                uIFDSItemNewInstance.setPark(fDSItem.getLocation());
                uIFDSItemNewInstance.setLand(fDSItem.getLand());
                uIFDSItemNewInstance.setItineraryItem(fDSItem);
                uIFDSItemNewInstance.setCardType(i);
                return uIFDSItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIFDSItem = uIFDSItemNewInstance;
                getClassTarget().getName();
                return uIFDSItem;
            } catch (InstantiationException unused2) {
                uIFDSItem = uIFDSItemNewInstance;
                getClassTarget().getName();
                return uIFDSItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
