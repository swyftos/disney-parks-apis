package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.VirtualQueueItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.VirtualQueueItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface VirtualQueueItemDao {
    List<VirtualQueueItemWrapper> getAllVQItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    VirtualQueueItemWrapper getVQItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertVQItemEntity(VirtualQueueItemEntity virtualQueueItemEntity);
}
