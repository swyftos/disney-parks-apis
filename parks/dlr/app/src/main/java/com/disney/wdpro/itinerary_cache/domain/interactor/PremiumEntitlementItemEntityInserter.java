package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityIntegerWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.line_entitlement.PremiumEntitlementItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class PremiumEntitlementItemEntityInserter extends ItineraryFacilityItemEntityInserter<PremiumEntitlementItem> {
    private final PremiumEntitlementItemDao premiumEntitlementItemDao;

    @Inject
    PremiumEntitlementItemEntityInserter(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, PremiumEntitlementItemDao premiumEntitlementItemDao) {
        super(guestDao, itineraryFacilityItemDao);
        this.premiumEntitlementItemDao = premiumEntitlementItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemEntityInserter, com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, PremiumEntitlementItem premiumEntitlementItem, EntityStatus entityStatus) {
        super.insertItineraryItem(str, premiumEntitlementItem, entityStatus);
        PremiumEntitlementItemEntity premiumEntitlementItemEntity = new PremiumEntitlementItemEntity(new SecurityStringWrapper(this.encryptionHelper, premiumEntitlementItem.getId()));
        premiumEntitlementItemEntity.setAllDay(premiumEntitlementItem.isAllDay());
        premiumEntitlementItemEntity.setGuestsWithRedemptionsRemaining(new SecurityIntegerWrapper(this.encryptionHelper, premiumEntitlementItem.getGuestsWithRedemptionsRemaining()));
        premiumEntitlementItemEntity.setMultipleExperiences(premiumEntitlementItem.hasMultipleExperiences());
        premiumEntitlementItemEntity.setMultipleLocations(premiumEntitlementItem.hasMultipleLocations());
        premiumEntitlementItemEntity.setMultiDay(premiumEntitlementItem.hasMultiDay());
        premiumEntitlementItemEntity.setMultipleParks(premiumEntitlementItem.hasMultipleParks());
        premiumEntitlementItemEntity.setKind(premiumEntitlementItem.getKind());
        premiumEntitlementItemEntity.setStatus(premiumEntitlementItem.getStatus());
        premiumEntitlementItemEntity.setReservationType(premiumEntitlementItem.getReservationType());
        premiumEntitlementItemEntity.setOverrideTimes(premiumEntitlementItem.hasOverrideTimes());
        premiumEntitlementItemEntity.setDisplayStartDate(premiumEntitlementItem.getDisplayStartDate());
        premiumEntitlementItemEntity.setDisplayStartTime(premiumEntitlementItem.getDisplayStartTime());
        premiumEntitlementItemEntity.setDisplayEndDate(premiumEntitlementItem.getDisplayEndDate());
        premiumEntitlementItemEntity.setDisplayEndTime(premiumEntitlementItem.getDisplayEndTime());
        premiumEntitlementItemEntity.setShowStartTime(premiumEntitlementItem.getShowStartTime());
        premiumEntitlementItemEntity.setOperationalDay(premiumEntitlementItem.getOperationalDay());
        premiumEntitlementItemEntity.setSlot(premiumEntitlementItem.getSlot());
        premiumEntitlementItemEntity.setModifiable(premiumEntitlementItem.isModifiable());
        premiumEntitlementItemEntity.setCancellable(premiumEntitlementItem.isCancellable());
        premiumEntitlementItemEntity.setRecommendation(premiumEntitlementItem.isRecommendation());
        premiumEntitlementItemEntity.setAssets(premiumEntitlementItem.getAssets());
        premiumEntitlementItemEntity.setExperienceEndsBeforeParkClose(premiumEntitlementItem.getExperienceEndsBeforeParkClose());
        premiumEntitlementItemEntity.setShowStartDateTime(premiumEntitlementItem.getShowStartDateTime());
        premiumEntitlementItemEntity.setShowEndDateTime(premiumEntitlementItem.getShowEndDateTime());
        this.premiumEntitlementItemDao.insertPremiumEntitlementItem(premiumEntitlementItemEntity);
    }
}
