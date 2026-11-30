package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.DlrAccommodationEntity;
import com.disney.wdpro.itinerary_cache.model.entity.DlrResortItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.wrapper.DlrResortItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface DlrResortItemDao {
    List<DlrResortItemWrapper> getAllResortItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    DlrResortItemWrapper getClosestResortReservation(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    DlrResortItemWrapper getResortItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertAccommodations(DlrAccommodationEntity dlrAccommodationEntity);

    void insertResorts(DlrResortItemEntity dlrResortItemEntity);
}
