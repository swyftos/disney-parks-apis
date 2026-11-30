package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.FastPassItemEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityIntegerWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class FastPassItemEntityInserter extends ItineraryFacilityItemEntityInserter<FastPassItem> {
    private final FastPassItemDao fastPassItemDao;

    @Inject
    FastPassItemEntityInserter(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, FastPassItemDao fastPassItemDao) {
        super(guestDao, itineraryFacilityItemDao);
        this.fastPassItemDao = fastPassItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemEntityInserter, com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, FastPassItem fastPassItem, EntityStatus entityStatus) {
        super.insertItineraryItem(str, fastPassItem, entityStatus);
        FastPassItemEntity fastPassItemEntity = new FastPassItemEntity(new SecurityStringWrapper(this.encryptionHelper, fastPassItem.getId()));
        fastPassItemEntity.setAllDay(fastPassItem.isAllDay());
        fastPassItemEntity.setGuestsWithRedemptionsRemaining(new SecurityIntegerWrapper(this.encryptionHelper, fastPassItem.getGuestsWithRedemptionsRemaining()));
        fastPassItemEntity.setMultipleExperiences(fastPassItem.hasMultipleExperiences());
        fastPassItemEntity.setMultipleLocations(fastPassItem.hasMultipleLocations());
        fastPassItemEntity.setMultiDay(fastPassItem.hasMultiDay());
        fastPassItemEntity.setMultipleParks(fastPassItem.hasMultipleParks());
        fastPassItemEntity.setSubType(fastPassItem.getSubType());
        fastPassItemEntity.setKind(fastPassItem.getKind());
        fastPassItemEntity.setStatus(fastPassItem.getStatus());
        fastPassItemEntity.setReservationType(fastPassItem.getReservationType());
        fastPassItemEntity.setOverrideTimes(fastPassItem.hasOverrideTimes());
        fastPassItemEntity.setDisplayStartDate(fastPassItem.getDisplayStartDate());
        fastPassItemEntity.setDisplayStartTime(fastPassItem.getDisplayStartTime());
        fastPassItemEntity.setDisplayEndDate(fastPassItem.getDisplayEndDate());
        fastPassItemEntity.setDisplayEndTime(fastPassItem.getDisplayEndTime());
        fastPassItemEntity.setShowStartTime(fastPassItem.getShowStartTime());
        fastPassItemEntity.setOperationalDay(fastPassItem.getOperationalDay());
        fastPassItemEntity.setSlot(fastPassItem.getSlot());
        fastPassItemEntity.setModifiable(fastPassItem.isModifiable());
        fastPassItemEntity.setCancellable(fastPassItem.isCancellable());
        fastPassItemEntity.setRecommendation(fastPassItem.isRecommendation());
        fastPassItemEntity.setAssets(fastPassItem.getAssets());
        fastPassItemEntity.setExperienceEndsBeforeParkClose(fastPassItem.getExperienceEndsBeforeParkClose());
        fastPassItemEntity.setShowStartDateTime(fastPassItem.getShowStartDateTime());
        fastPassItemEntity.setShowEndDateTime(fastPassItem.getShowEndDateTime());
        this.fastPassItemDao.insertFastPassItemEntity(fastPassItemEntity);
    }
}
