package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ResortHotelBenefitItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.ResortHotelBenefitItemWrapper;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class ResortHotelBenefitItemWrapperTransformer extends ItineraryFacilityItemWrapperTransformer<ResortHotelBenefitItemWrapper, ResortHotelBenefitItem, ResortHotelBenefitItem.Builder> {
    @Inject
    ResortHotelBenefitItemWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        super(guestWrapperTransformer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public ResortHotelBenefitItem.Builder createBuilder(ResortHotelBenefitItemWrapper resortHotelBenefitItemWrapper) {
        ItineraryItemEntity itineraryItem = resortHotelBenefitItemWrapper.getItineraryItem();
        ItineraryFacilityItemEntity itineraryFacilityItem = resortHotelBenefitItemWrapper.getItineraryFacilityItem();
        ResortHotelBenefitItemEntity resortHotelBenefitItemEntity = resortHotelBenefitItemWrapper.getResortHotelBenefitItemEntity();
        return new ResortHotelBenefitItem.Builder(itineraryItem.getId().getValue(), itineraryItem.getOwnerId().getValue(), itineraryItem.getType(), itineraryFacilityItem.getFacilityId().getValue(), resortHotelBenefitItemEntity.getKind(), resortHotelBenefitItemEntity.getStatus());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryFacilityItemWrapperTransformer, com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public ResortHotelBenefitItem.Builder appendInformationToBuilder(ResortHotelBenefitItemWrapper resortHotelBenefitItemWrapper, ResortHotelBenefitItem.Builder builder) {
        ResortHotelBenefitItemEntity resortHotelBenefitItemEntity = resortHotelBenefitItemWrapper.getResortHotelBenefitItemEntity();
        builder.allDay(resortHotelBenefitItemEntity.isAllDay()).multipleExperiences(resortHotelBenefitItemEntity.isMultipleExperiences()).multipleLocations(resortHotelBenefitItemEntity.isMultipleLocations()).multipleParks(resortHotelBenefitItemEntity.hasMultipleParks()).experienceEndsBeforeParkClose(resortHotelBenefitItemEntity.getExperienceEndsBeforeParkClose()).showStartDateTime(resortHotelBenefitItemEntity.getShowStartDateTime()).showEndDateTime(resortHotelBenefitItemEntity.getShowEndDateTime()).guestsWithRedemptionsRemaining(resortHotelBenefitItemEntity.getGuestsWithRedemptionsRemaining().getValue().intValue()).overrideTimes(resortHotelBenefitItemEntity.hasOverrideTimes()).reservationType(resortHotelBenefitItemEntity.getReservationType()).displayStartDate(resortHotelBenefitItemEntity.getDisplayStartDate()).displayStartTime(resortHotelBenefitItemEntity.getDisplayStartTime()).displayEndDate(resortHotelBenefitItemEntity.getDisplayEndDate()).displayEndTime(resortHotelBenefitItemEntity.getDisplayEndTime()).showStartTime(resortHotelBenefitItemEntity.getShowStartTime()).operationalDay(resortHotelBenefitItemEntity.getOperationalDay()).slot(resortHotelBenefitItemEntity.getSlot()).modifiable(resortHotelBenefitItemEntity.isModifiable()).cancellable(resortHotelBenefitItemEntity.isCancellable()).recommendation(resortHotelBenefitItemEntity.isRecommendation()).assets(resortHotelBenefitItemEntity.getAssets());
        return super.appendInformationToBuilder(resortHotelBenefitItemWrapper, builder);
    }
}
