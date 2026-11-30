package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class PersonalScheduleItemEntityInserter extends BaseItineraryEntityInserter<PersonalScheduleItem> {
    private final PersonalScheduleItemDao personalScheduleItemDao;

    @Inject
    PersonalScheduleItemEntityInserter(GuestDao guestDao, PersonalScheduleItemDao personalScheduleItemDao) {
        super(guestDao);
        this.personalScheduleItemDao = personalScheduleItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, PersonalScheduleItem personalScheduleItem, EntityStatus entityStatus) {
        PersonalScheduleItemEntity personalScheduleItemEntity = new PersonalScheduleItemEntity(new SecurityStringWrapper(this.encryptionHelper, personalScheduleItem.getId()));
        personalScheduleItemEntity.setEntitlementName(personalScheduleItem.getEntitlementName());
        personalScheduleItemEntity.setFacilityName(personalScheduleItem.getFacilityName());
        personalScheduleItemEntity.setDescription(personalScheduleItem.getDescription());
        this.personalScheduleItemDao.insertPersonalScheduleItemEntity(personalScheduleItemEntity);
    }
}
