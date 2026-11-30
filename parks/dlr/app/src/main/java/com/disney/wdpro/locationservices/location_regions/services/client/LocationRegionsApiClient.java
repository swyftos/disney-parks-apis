package com.disney.wdpro.locationservices.location_regions.services.client;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.client.input_resource.InputResource;
import com.disney.wdpro.locationservices.location_regions.services.client.region_resource.RegionResource;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.RemoteConfigurationResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "inputResource", "Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResource;", "regionResource", "Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResource;", "remoteConfigurationResource", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResource;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LocationRegionsApiClient {
    @NotNull
    InputResource inputResource();

    @NotNull
    RegionResource regionResource();

    @NotNull
    RemoteConfigurationResource remoteConfigurationResource();
}
