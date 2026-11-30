package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.ResortHotelBenefitItemEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityIntegerWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class ResortHotelBenefitEntityInserter extends ItineraryFacilityItemEntityInserter<ResortHotelBenefitItem> {
    private final ResortHotelBenefitItemDao resortHotelBenefitItemDao;

    @Inject
    ResortHotelBenefitEntityInserter(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, ResortHotelBenefitItemDao resortHotelBenefitItemDao) {
        super(guestDao, itineraryFacilityItemDao);
        this.resortHotelBenefitItemDao = resortHotelBenefitItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemEntityInserter, com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, ResortHotelBenefitItem resortHotelBenefitItem, EntityStatus entityStatus) {
        super.insertItineraryItem(str, resortHotelBenefitItem, entityStatus);
        ResortHotelBenefitItemEntity resortHotelBenefitItemEntity = new ResortHotelBenefitItemEntity(new SecurityStringWrapper(this.encryptionHelper, resortHotelBenefitItem.getId()));
        resortHotelBenefitItemEntity.setAllDay(resortHotelBenefitItem.isAllDay());
        resortHotelBenefitItemEntity.setGuestsWithRedemptionsRemaining(new SecurityIntegerWrapper(this.encryptionHelper, resortHotelBenefitItem.getGuestsWithRedemptionsRemaining()));
        resortHotelBenefitItemEntity.setMultipleExperiences(resortHotelBenefitItem.hasMultipleExperiences());
        resortHotelBenefitItemEntity.setMultipleLocations(resortHotelBenefitItem.hasMultipleLocations());
        resortHotelBenefitItemEntity.setMultiDay(resortHotelBenefitItem.hasMultiDay());
        resortHotelBenefitItemEntity.setMultipleParks(resortHotelBenefitItem.hasMultipleParks());
        resortHotelBenefitItemEntity.setKind(resortHotelBenefitItem.getKind());
        resortHotelBenefitItemEntity.setStatus(resortHotelBenefitItem.getStatus());
        resortHotelBenefitItemEntity.setReservationType(resortHotelBenefitItem.getReservationType());
        resortHotelBenefitItemEntity.setOverrideTimes(resortHotelBenefitItem.hasOverrideTimes());
        resortHotelBenefitItemEntity.setDisplayStartDate(resortHotelBenefitItem.getDisplayStartDate());
        resortHotelBenefitItemEntity.setDisplayStartTime(resortHotelBenefitItem.getDisplayStartTime());
        resortHotelBenefitItemEntity.setDisplayEndDate(resortHotelBenefitItem.getDisplayEndDate());
        resortHotelBenefitItemEntity.setDisplayEndTime(resortHotelBenefitItem.getDisplayEndTime());
        resortHotelBenefitItemEntity.setShowStartTime(resortHotelBenefitItem.getShowStartTime());
        resortHotelBenefitItemEntity.setOperationalDay(resortHotelBenefitItem.getOperationalDay());
        resortHotelBenefitItemEntity.setSlot(resortHotelBenefitItem.getSlot());
        resortHotelBenefitItemEntity.setModifiable(resortHotelBenefitItem.isModifiable());
        resortHotelBenefitItemEntity.setCancellable(resortHotelBenefitItem.isCancellable());
        resortHotelBenefitItemEntity.setRecommendation(resortHotelBenefitItem.isRecommendation());
        resortHotelBenefitItemEntity.setAssets(resortHotelBenefitItem.getAssets());
        resortHotelBenefitItemEntity.setExperienceEndsBeforeParkClose(resortHotelBenefitItem.getExperienceEndsBeforeParkClose());
        resortHotelBenefitItemEntity.setShowStartDateTime(resortHotelBenefitItem.getShowStartDateTime());
        resortHotelBenefitItemEntity.setShowEndDateTime(resortHotelBenefitItem.getShowEndDateTime());
        this.resortHotelBenefitItemDao.insertItem(resortHotelBenefitItemEntity);
    }
}
