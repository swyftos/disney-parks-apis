package com.disney.wdpro.service.business.itinerary;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.business.CacheRegions;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.e0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface ItineraryApiClient extends CacheContextModifier<ItineraryApiClient> {
    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    boolean cancelActivityReservation(String str) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    void invalidateItineraryServicesCache();

    @Cacheable(region = CacheRegions.MY_PLANS)
    @Deprecated
    e0<ItineraryItem> retrieveItineraryItems(ItineraryApiRequest itineraryApiRequest) throws IOException;

    @Cacheable(region = CacheRegions.MY_PLANS)
    ItineraryResponse retrieveMyPlans(ItineraryApiRequest itineraryApiRequest) throws IOException;
}
