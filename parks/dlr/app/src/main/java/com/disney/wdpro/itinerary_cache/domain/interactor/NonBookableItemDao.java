package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.NonBookableItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.NonBookableItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface NonBookableItemDao {
    List<NonBookableItemWrapper> getAllNonBookableItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    NonBookableItemWrapper getNonBookableItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertNonBookableItemEntity(NonBookableItemEntity nonBookableItemEntity);
}
