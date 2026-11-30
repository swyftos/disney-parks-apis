package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.DiningItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.security.SecurityBooleanWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.dining.DiningItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class DiningItemEntityInserter extends ItineraryFacilityItemEntityInserter<DiningItem> {
    private final DiningItemDao diningItemDao;

    @Inject
    DiningItemEntityInserter(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, DiningItemDao diningItemDao) {
        super(guestDao, itineraryFacilityItemDao);
        this.diningItemDao = diningItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemEntityInserter, com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, DiningItem diningItem, EntityStatus entityStatus) {
        super.insertItineraryItem(str, diningItem, entityStatus);
        DiningItemEntity diningItemEntity = new DiningItemEntity(new SecurityStringWrapper(this.encryptionHelper, diningItem.getId()));
        diningItemEntity.setConfirmationNumber(new SecurityStringWrapper(this.encryptionHelper, diningItem.getConfirmationNumber()));
        diningItemEntity.setCreditCardGuaranteed(diningItem.isCreditCardGuaranteed());
        diningItemEntity.setHasAllergies(new SecurityBooleanWrapper(this.encryptionHelper, diningItem.isHasAllergies()));
        diningItemEntity.setHasSpecialRequests(new SecurityBooleanWrapper(this.encryptionHelper, diningItem.isHasSpecialRequests()));
        diningItemEntity.setMealPeriod(diningItem.getMealPeriod());
        diningItemEntity.setDiningAsset(diningItem.getDiningAsset());
        diningItemEntity.setDiningAddOns(diningItem.getAddOns());
        diningItemEntity.setSpecialRequests(diningItem.getSpecialRequests());
        diningItemEntity.setAllergies(diningItem.getAllergies());
        diningItemEntity.setPrepaid(diningItem.getPrepaid());
        this.diningItemDao.insertDiningItemEntity(diningItemEntity);
    }
}
