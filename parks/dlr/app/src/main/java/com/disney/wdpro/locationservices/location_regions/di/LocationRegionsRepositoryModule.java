package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.UploadGeofenceEventRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.UploadGeofenceEventRepositoryImpl;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationRepositoryImpl;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.DTOToUploadSingleGuestGPSRequestMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepositoryImpl;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.AvailableRegionsDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.RegionLevelMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepositoryImpl;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.RemoteConfigDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.SourceMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J0\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020\tH\u0007J\b\u0010 \u001a\u00020\u000bH\u0007J\r\u0010!\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020\u0018H\u0007J\b\u0010$\u001a\u00020\u001eH\u0007¨\u0006%"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsRepositoryModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideAvailableRegionsRepository", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepository;", "apiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "availableRegionsDTOMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/AvailableRegionsDTOMapper;", "regionLevelMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/mapper/RegionLevelMapper;", "provideUploadGeofenceRepository", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/UploadGeofenceEventRepository;", "repoImpl", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/UploadGeofenceEventRepositoryImpl;", "provideUploadSingleGuestGPSLocationRepository", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/UploadSingleGuestGPSLocationsRepository;", "requestMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/DTOToUploadSingleGuestGPSRequestMapper;", "provideUploadSingleGuestGPSLocationRepository$location_regions_release", "provideRemoteConfigRepository", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRepository;", "remoteConfigDTOMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/RemoteConfigDTOMapper;", "sharedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper;", "sourceMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/SourceMapper;", "provideAvailableRegionsDTOMapper", "provideRegionLevelMapper", "provideDTOToUploadSingleGuestGPSRequestMapper", "provideDTOToUploadSingleGuestGPSRequestMapper$location_regions_release", "provideRemoteConfigDTOMapper", "providesSourceMapper", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsRepositoryModule {
    @Singleton
    @NotNull
    public final AvailableRegionsDTOMapper provideAvailableRegionsDTOMapper() {
        return new AvailableRegionsDTOMapper();
    }

    @Singleton
    @NotNull
    public final AvailableRegionsRepository provideAvailableRegionsRepository(@NotNull LocationRegionsApiClient apiClient, @NotNull AvailableRegionsDTOMapper availableRegionsDTOMapper, @NotNull RegionLevelMapper regionLevelMapper) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(availableRegionsDTOMapper, "availableRegionsDTOMapper");
        Intrinsics.checkNotNullParameter(regionLevelMapper, "regionLevelMapper");
        return new AvailableRegionsRepositoryImpl(apiClient, availableRegionsDTOMapper, regionLevelMapper);
    }

    @Singleton
    @NotNull
    public final DTOToUploadSingleGuestGPSRequestMapper provideDTOToUploadSingleGuestGPSRequestMapper$location_regions_release() {
        return new DTOToUploadSingleGuestGPSRequestMapper();
    }

    @Singleton
    @NotNull
    public final RegionLevelMapper provideRegionLevelMapper() {
        return new RegionLevelMapper();
    }

    @Singleton
    @NotNull
    public final RemoteConfigDTOMapper provideRemoteConfigDTOMapper() {
        return new RemoteConfigDTOMapper();
    }

    @Singleton
    @NotNull
    public final RemoteConfigRepository provideRemoteConfigRepository(@NotNull LocationRegionsApiClient apiClient, @NotNull RemoteConfigDTOMapper remoteConfigDTOMapper, @NotNull RemoteConfigSharedPrefs sharedPrefs, @NotNull RemoteConfigDataMapper mapper, @NotNull SourceMapper sourceMapper) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(remoteConfigDTOMapper, "remoteConfigDTOMapper");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(sourceMapper, "sourceMapper");
        return new RemoteConfigRepositoryImpl(apiClient, remoteConfigDTOMapper, sharedPrefs, mapper, sourceMapper);
    }

    @Singleton
    @NotNull
    public final UploadGeofenceEventRepository provideUploadGeofenceRepository(@NotNull UploadGeofenceEventRepositoryImpl repoImpl) {
        Intrinsics.checkNotNullParameter(repoImpl, "repoImpl");
        return repoImpl;
    }

    @Singleton
    @NotNull
    public final UploadSingleGuestGPSLocationsRepository provideUploadSingleGuestGPSLocationRepository$location_regions_release(@NotNull LocationRegionsApiClient apiClient, @NotNull DTOToUploadSingleGuestGPSRequestMapper requestMapper) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(requestMapper, "requestMapper");
        return new UploadSingleGuestGPSLocationRepositoryImpl(apiClient, requestMapper);
    }

    @Singleton
    @NotNull
    public final SourceMapper providesSourceMapper() {
        return new SourceMapper();
    }
}
