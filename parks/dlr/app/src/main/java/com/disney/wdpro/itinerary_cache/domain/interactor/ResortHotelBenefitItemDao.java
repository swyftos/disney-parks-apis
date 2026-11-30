package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.ResortHotelBenefitItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.ResortHotelBenefitItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface ResortHotelBenefitItemDao {
    List<ResortHotelBenefitItemWrapper> getAllItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    ResortHotelBenefitItemWrapper getItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertItem(ResortHotelBenefitItemEntity resortHotelBenefitItemEntity);
}
