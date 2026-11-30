package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.PersonalScheduleItemWrapper;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class PersonalScheduleItemWrapperTransformer extends ItineraryItemWrapperTransformer<PersonalScheduleItemWrapper, PersonalScheduleItem, PersonalScheduleItem.Builder> {
    @Inject
    PersonalScheduleItemWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        super(guestWrapperTransformer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public PersonalScheduleItem.Builder appendInformationToBuilder(PersonalScheduleItemWrapper personalScheduleItemWrapper, PersonalScheduleItem.Builder builder) {
        PersonalScheduleItemEntity personalScheduleItem = personalScheduleItemWrapper.getPersonalScheduleItem();
        builder.facilityName(personalScheduleItem.getFacilityName()).entitlementName(personalScheduleItem.getEntitlementName()).description(personalScheduleItem.getDescription());
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public PersonalScheduleItem.Builder createBuilder(PersonalScheduleItemWrapper personalScheduleItemWrapper) {
        ItineraryItemEntity itineraryItem = personalScheduleItemWrapper.getItineraryItem();
        return new PersonalScheduleItem.Builder(itineraryItem.getId().getValue(), itineraryItem.getOwnerId().getValue(), itineraryItem.getType());
    }
}
