package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model.UploadSingleGuestGPSLocationsRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseServiceResponse;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadSingleGuestGPSLocationsUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource.GetAvailableRegionsUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config.GetRemoteConfigUseCase;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\b\u001a\u00020\u000eH\u0007J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\b\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsDomainModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideUploadSingleGuestGPSLocationsUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/model/UploadSingleGuestGPSLocationsRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", "repo", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/UploadSingleGuestGPSLocationsRepository;", "provideUploadSingleGuestGPSLocationsUseCase$location_regions_release", "provideGetAvailableRegionsUseCase", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/AvailableRegionsRepository;", "provideGetRemoteConfigUseCase", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/RemoteConfigRepository;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsDomainModule {
    @Singleton
    @NotNull
    public final BaseIOUseCase<AvailableRegionsRequestParams, AvailableRegionsDTO> provideGetAvailableRegionsUseCase(@NotNull AvailableRegionsRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new GetAvailableRegionsUseCase(repo);
    }

    @Singleton
    @NotNull
    public final BaseIOUseCase<RemoteConfigRequestParams, ClientConfigDTO> provideGetRemoteConfigUseCase(@NotNull RemoteConfigRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new GetRemoteConfigUseCase(repo);
    }

    @Singleton
    @NotNull
    public final BaseIOUseCase<UploadSingleGuestGPSLocationsRequestParams, BaseServiceResponse> provideUploadSingleGuestGPSLocationsUseCase$location_regions_release(@NotNull UploadSingleGuestGPSLocationsRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new UploadSingleGuestGPSLocationsUseCase(repo);
    }
}
