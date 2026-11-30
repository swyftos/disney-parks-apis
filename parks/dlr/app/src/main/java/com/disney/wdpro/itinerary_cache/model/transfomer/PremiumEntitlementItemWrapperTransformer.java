package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.PremiumEntitlementItemWrapper;
import com.disney.wdpro.service.model.line_entitlement.PremiumEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class PremiumEntitlementItemWrapperTransformer extends ItineraryFacilityItemWrapperTransformer<PremiumEntitlementItemWrapper, PremiumEntitlementItem, PremiumEntitlementItem.Builder> {
    @Inject
    PremiumEntitlementItemWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        super(guestWrapperTransformer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public PremiumEntitlementItem.Builder createBuilder(PremiumEntitlementItemWrapper premiumEntitlementItemWrapper) {
        ItineraryItemEntity itineraryItem = premiumEntitlementItemWrapper.getItineraryItem();
        ItineraryFacilityItemEntity itineraryFacilityItem = premiumEntitlementItemWrapper.getItineraryFacilityItem();
        PremiumEntitlementItemEntity premiumItem = premiumEntitlementItemWrapper.getPremiumItem();
        return new PremiumEntitlementItem.Builder(itineraryItem.getId().getValue(), itineraryItem.getOwnerId().getValue(), itineraryItem.getType(), itineraryFacilityItem.getFacilityId().getValue(), premiumItem.getKind(), premiumItem.getStatus());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryFacilityItemWrapperTransformer, com.disney.wdpro.itinerary_cache.model.transfomer.ItineraryItemWrapperTransformer
    public PremiumEntitlementItem.Builder appendInformationToBuilder(PremiumEntitlementItemWrapper premiumEntitlementItemWrapper, PremiumEntitlementItem.Builder builder) {
        PremiumEntitlementItemEntity premiumItem = premiumEntitlementItemWrapper.getPremiumItem();
        builder.allDay(premiumItem.isAllDay()).multipleExperiences(premiumItem.isMultipleExperiences()).multipleLocations(premiumItem.isMultipleLocations()).multipleParks(premiumItem.hasMultipleParks()).experienceEndsBeforeParkClose(premiumItem.getExperienceEndsBeforeParkClose()).showStartDateTime(premiumItem.getShowStartDateTime()).showEndDateTime(premiumItem.getShowEndDateTime()).guestsWithRedemptionsRemaining(premiumItem.getGuestsWithRedemptionsRemaining().getValue().intValue()).overrideTimes(premiumItem.hasOverrideTimes()).reservationType(premiumItem.getReservationType()).displayStartDate(premiumItem.getDisplayStartDate()).displayStartTime(premiumItem.getDisplayStartTime()).displayEndDate(premiumItem.getDisplayEndDate()).displayEndTime(premiumItem.getDisplayEndTime()).showStartTime(premiumItem.getShowStartTime()).operationalDay(premiumItem.getOperationalDay()).slot(premiumItem.getSlot()).modifiable(premiumItem.isModifiable()).cancellable(premiumItem.isCancellable()).recommendation(premiumItem.isRecommendation()).assets(premiumItem.getAssets());
        return super.appendInformationToBuilder(premiumEntitlementItemWrapper, builder);
    }
}
