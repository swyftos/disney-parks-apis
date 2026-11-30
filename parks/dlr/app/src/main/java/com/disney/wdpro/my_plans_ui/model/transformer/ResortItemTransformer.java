package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.service.model.resort.ResortItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class ResortItemTransformer extends ItineraryItemTransformer<ResortItem, UIResortItem> {
    private final ItineraryItemTransformerUtils itineraryItemTransformerUtils;

    public ResortItemTransformer(Class<? extends UIResortItem> cls, ItineraryItemTransformerUtils itineraryItemTransformerUtils) {
        super(cls);
        this.itineraryItemTransformerUtils = itineraryItemTransformerUtils;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIResortItem transform(ResortItem resortItem, int i) {
        UIResortItem uIResortItem = null;
        if (resortItem == null) {
            return null;
        }
        try {
            UIResortItem uIResortItemNewInstance = getClassTarget().newInstance();
            try {
                uIResortItemNewInstance.setId(resortItem.getId());
                uIResortItemNewInstance.setType(resortItem.getType());
                uIResortItemNewInstance.setFacilityId(resortItem.getFacilityId());
                uIResortItemNewInstance.setName(resortItem.getName());
                uIResortItemNewInstance.setStartDate(resortItem.getStartDateTime());
                uIResortItemNewInstance.setEndDate(resortItem.getEndDateTime());
                uIResortItemNewInstance.setResortArea(resortItem.getResortArea());
                uIResortItemNewInstance.setGuestNumber(resortItem.getGuests() != null ? resortItem.getGuests().size() : 0);
                uIResortItemNewInstance.setLoggedUserPresent(this.itineraryItemTransformerUtils.isGuestPartOfReservation(resortItem.getAccommodations()));
                uIResortItemNewInstance.setItineraryItem(resortItem);
                uIResortItemNewInstance.setCardType(i);
                uIResortItemNewInstance.setWaterparkAccessElegible(resortItem.getWaterparkAccessEligible());
                if (resortItem.getOlciEligibility() != null) {
                    uIResortItemNewInstance.setOlciStatusDescription(resortItem.getOlciEligibility().getStatus());
                }
                return uIResortItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIResortItem = uIResortItemNewInstance;
                getClassTarget().getName();
                return uIResortItem;
            } catch (InstantiationException unused2) {
                uIResortItem = uIResortItemNewInstance;
                getClassTarget().getName();
                return uIResortItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
