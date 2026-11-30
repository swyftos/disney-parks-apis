package com.disney.wdpro.locationservices.location_regions.services.client.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResource;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getRemoteConfig", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "manufacturer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "model", "os", "platform", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "version", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RemoteConfigurationResource {
    @Nullable
    ClientConfig getRemoteConfig(@NotNull String manufacturer, @NotNull String model, @NotNull String os, @NotNull String platform, @NotNull Source source, @NotNull String version);
}
