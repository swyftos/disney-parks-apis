package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.LineEntitlementItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.LineEntitlementItemWrapper;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class LineEntitlementItemWrapperTransformer extends ItineraryFacilityItemWrapperTransformer<LineEntitlementItemWrapper, LineEntitlementItem, LineEntitlementItem.Builder> {
    @Inject
    LineEntitlementItemWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        super(guestWrapperTransformer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public LineEntitlementItem.Builder createBuilder(LineEntitlementItemWrapper lineEntitlementItemWrapper) {
        ItineraryItemEntity itineraryItem = lineEntitlementItemWrapper.getItineraryItem();
        ItineraryFacilityItemEntity itineraryFacilityItem = lineEntitlementItemWrapper.getItineraryFacilityItem();
        LineEntitlementItemEntity lineEntitlementItem = lineEntitlementItemWrapper.getLineEntitlementItem();
        return new LineEntitlementItem.Builder(itineraryItem.getId().getValue(), itineraryItem.getOwnerId().getValue(), itineraryItem.getType(), itineraryFacilityItem.getFacilityId().getValue(), lineEntitlementItem.getKind(), lineEntitlementItem.getStatus());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryFacilityItemWrapperTransformer, com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public LineEntitlementItem.Builder appendInformationToBuilder(LineEntitlementItemWrapper lineEntitlementItemWrapper, LineEntitlementItem.Builder builder) {
        LineEntitlementItemEntity lineEntitlementItem = lineEntitlementItemWrapper.getLineEntitlementItem();
        builder.allDay(lineEntitlementItem.isAllDay()).multipleExperiences(lineEntitlementItem.isMultipleExperiences()).multipleLocations(lineEntitlementItem.isMultipleLocations()).multipleParks(lineEntitlementItem.hasMultipleParks()).experienceEndsBeforeParkClose(lineEntitlementItem.getExperienceEndsBeforeParkClose()).showStartDateTime(lineEntitlementItem.getShowStartDateTime()).showEndDateTime(lineEntitlementItem.getShowEndDateTime()).guestsWithRedemptionsRemaining(lineEntitlementItem.getGuestsWithRedemptionsRemaining().getValue().intValue()).overrideTimes(lineEntitlementItem.hasOverrideTimes()).reservationType(lineEntitlementItem.getReservationType()).displayStartDate(lineEntitlementItem.getDisplayStartDate()).displayStartTime(lineEntitlementItem.getDisplayStartTime()).displayEndDate(lineEntitlementItem.getDisplayEndDate()).displayEndTime(lineEntitlementItem.getDisplayEndTime()).showStartTime(lineEntitlementItem.getShowStartTime()).operationalDay(lineEntitlementItem.getOperationalDay()).slot(lineEntitlementItem.getSlot()).modifiable(lineEntitlementItem.isModifiable()).cancellable(lineEntitlementItem.isCancellable()).recommendation(lineEntitlementItem.isRecommendation()).assets(lineEntitlementItem.getAssets());
        return super.appendInformationToBuilder(lineEntitlementItemWrapper, builder);
    }
}
