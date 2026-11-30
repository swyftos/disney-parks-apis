package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.GeniePlusItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.GeniePlusItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface GeniePlusItemDao {
    GeniePlusItemWrapper getGeniePlusItemWrapper(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    List<GeniePlusItemWrapper> getGeniePlusItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    void insertGeniePlus(GeniePlusItemEntity geniePlusItemEntity);
}
