package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.FastPassItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.FastPassItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface FastPassItemDao {
    List<FastPassItemWrapper> getAllFastPassItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    FastPassItemWrapper getFastPassItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertFastPassItemEntity(FastPassItemEntity fastPassItemEntity);
}
