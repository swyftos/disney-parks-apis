package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UIPersonalScheduleItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class PersonalScheduleItemTransformer extends ItineraryItemTransformer<PersonalScheduleItem, UIPersonalScheduleItem> {
    public PersonalScheduleItemTransformer(Class<? extends UIPersonalScheduleItem> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformer
    public UIItineraryItem transform(PersonalScheduleItem personalScheduleItem, int i) {
        UIPersonalScheduleItem uIPersonalScheduleItem = null;
        if (personalScheduleItem == null) {
            return null;
        }
        try {
            UIPersonalScheduleItem uIPersonalScheduleItemNewInstance = getClassTarget().newInstance();
            try {
                uIPersonalScheduleItemNewInstance.setId(personalScheduleItem.getId());
                uIPersonalScheduleItemNewInstance.setName(personalScheduleItem.getEntitlementName());
                uIPersonalScheduleItemNewInstance.setType(personalScheduleItem.getType());
                uIPersonalScheduleItemNewInstance.setPark(personalScheduleItem.getFacilityName());
                uIPersonalScheduleItemNewInstance.setStartDate(personalScheduleItem.getStartDateTime());
                uIPersonalScheduleItemNewInstance.setEndDate(personalScheduleItem.getEndDateTime());
                uIPersonalScheduleItemNewInstance.setDescription(personalScheduleItem.getDescription());
                uIPersonalScheduleItemNewInstance.setItineraryItem(personalScheduleItem);
                uIPersonalScheduleItemNewInstance.setCardType(i);
                return uIPersonalScheduleItemNewInstance;
            } catch (IllegalAccessException unused) {
                uIPersonalScheduleItem = uIPersonalScheduleItemNewInstance;
                getClassTarget().getName();
                return uIPersonalScheduleItem;
            } catch (InstantiationException unused2) {
                uIPersonalScheduleItem = uIPersonalScheduleItemNewInstance;
                getClassTarget().getName();
                return uIPersonalScheduleItem;
            }
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
    }
}
