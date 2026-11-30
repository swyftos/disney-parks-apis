package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.FDSItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryFDSItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface FDSItemDao {
    List<ItineraryFDSItemWrapper> getAllFDSItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    ItineraryFDSItemWrapper getFDSItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertFDSItem(FDSItemEntity fDSItemEntity);
}
