package com.disney.wdpro.locationservices.location_regions.services.client.region_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import com.disney.wdpro.locationservices.location_regions.services.models.AvailableRegions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResource;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAvailableRegions", "Lcom/disney/wdpro/locationservices/location_regions/services/models/AvailableRegions;", "level", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "parentRegionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "includeParentRegion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RegionResource {
    @NotNull
    AvailableRegions getAvailableRegions(@Nullable RegionLevel level, @Nullable String parentRegionId, boolean includeParentRegion);
}
