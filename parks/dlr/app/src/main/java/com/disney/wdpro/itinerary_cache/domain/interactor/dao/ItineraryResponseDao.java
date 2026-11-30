package com.disney.wdpro.itinerary_cache.domain.interactor.dao;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "insertItineraryResponse", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itineraryResponse", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;", "getItineraryResponse", "id", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ItineraryResponseDao {
    @NotNull
    ItineraryResponseEntity getItineraryResponse(@NotNull SecurityStringWrapper id);

    void insertItineraryResponse(@NotNull ItineraryResponseEntity itineraryResponse);
}
