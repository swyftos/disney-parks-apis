package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.AccommodationEntity;
import com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.AccommodationGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.AccommodationWrapper;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.google.common.base.k;
import com.google.common.collect.e0;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class AccommodationWrapperTransformer {
    private final GuestWrapperTransformer guestWrapperTransformer;

    @Inject
    AccommodationWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        this.guestWrapperTransformer = guestWrapperTransformer;
    }

    Accommodation mapWrapperToAccommodation(AccommodationWrapper accommodationWrapper) {
        AccommodationEntity accommodationEntity = accommodationWrapper.getAccommodationEntity();
        Accommodation.Builder builder = new Accommodation.Builder(accommodationEntity.getId().getValue(), accommodationEntity.getStatus(), accommodationEntity.getFacilityId().getValue());
        builder.name(accommodationEntity.getName()).arrivalDateTime(accommodationEntity.getArrivalDateTime()).departureDateTime(accommodationEntity.getDepartureDateTime()).resortArea(accommodationEntity.getResortArea()).resortCheckInTime(accommodationEntity.getResortCheckInTime()).resortCheckOutTime(accommodationEntity.getResortCheckOutTime()).code(accommodationEntity.getCode().getValue()).packageEntitlement(accommodationEntity.getPackageEntitlement()).room(accommodationEntity.getRoom().getValue()).partyMix(accommodationEntity.getPartyMix()).guests(e0.p(accommodationWrapper.getGuests()).y(new k<AccommodationGuestWrapper, Guest>() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.AccommodationWrapperTransformer.1
            public Guest apply(AccommodationGuestWrapper accommodationGuestWrapper) {
                Guest.Builder builderFillInformationOnGuestBuilder = AccommodationWrapperTransformer.this.guestWrapperTransformer.fillInformationOnGuestBuilder(new Guest.Builder(), accommodationGuestWrapper.getGuests().iterator().next());
                builderFillInformationOnGuestBuilder.roles(e0.p(accommodationGuestWrapper.getRoles()).y(new k<AccommodationGuestRoleEntity, String>() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.AccommodationWrapperTransformer.1.1
                    public String apply(AccommodationGuestRoleEntity accommodationGuestRoleEntity) {
                        return accommodationGuestRoleEntity.getRole();
                    }
                }).t());
                return builderFillInformationOnGuestBuilder.build();
            }
        }).t());
        return builder.build();
    }
}
