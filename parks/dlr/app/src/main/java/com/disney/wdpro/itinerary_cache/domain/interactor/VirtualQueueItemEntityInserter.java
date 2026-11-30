package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.VirtualQueueItemEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
class VirtualQueueItemEntityInserter extends ItineraryFacilityItemEntityInserter<VirtualQueueItem> {
    private final VirtualQueueItemDao vqDao;

    @Inject
    VirtualQueueItemEntityInserter(GuestDao guestDao, ItineraryFacilityItemDao itineraryFacilityItemDao, VirtualQueueItemDao virtualQueueItemDao) {
        super(guestDao, itineraryFacilityItemDao);
        this.vqDao = virtualQueueItemDao;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryFacilityItemEntityInserter, com.disney.wdpro.itinerary_cache.domain.interactor.BaseItineraryEntityInserter
    public void insertItineraryItem(String str, VirtualQueueItem virtualQueueItem, EntityStatus entityStatus) {
        super.insertItineraryItem(str, virtualQueueItem, entityStatus);
        VirtualQueueItemEntity virtualQueueItemEntity = new VirtualQueueItemEntity(new SecurityStringWrapper(this.encryptionHelper, virtualQueueItem.getId()));
        virtualQueueItemEntity.setStatus(virtualQueueItem.getStatus());
        virtualQueueItemEntity.setBoardingGroup(virtualQueueItem.getBoardingGroup());
        virtualQueueItemEntity.setLineWaitTime(virtualQueueItem.getLineWaitTime());
        virtualQueueItemEntity.setExpectedSummoningTime(virtualQueueItem.getExpectedSummoningTime());
        virtualQueueItemEntity.setContentId(virtualQueueItem.getContentId());
        virtualQueueItemEntity.setRedeemWithBarcode(virtualQueueItem.isRedeemWithBarcode());
        virtualQueueItemEntity.setQueueId(virtualQueueItem.getQueueId());
        this.vqDao.insertVQItemEntity(virtualQueueItemEntity);
    }
}
