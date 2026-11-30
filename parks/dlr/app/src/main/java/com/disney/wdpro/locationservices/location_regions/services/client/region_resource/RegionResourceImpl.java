package com.disney.wdpro.locationservices.location_regions.services.client.region_resource;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.controllers.region_resource.AvailableRegionsParameters;
import com.disney.wdpro.locationservices.location_regions.services.controllers.region_resource.GetAvailableRegionsController;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import com.disney.wdpro.locationservices.location_regions.services.models.AvailableRegions;
import com.disney.wdpro.locationservices.location_regions.services.models.Region;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResource;", "config", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "deviceTime", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;)V", "controller", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/region_resource/GetAvailableRegionsController;", "getAvailableRegions", "Lcom/disney/wdpro/locationservices/location_regions/services/models/AvailableRegions;", "level", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/RegionLevel;", "parentRegionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "includeParentRegion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegionResourceImpl implements RegionResource {

    @NotNull
    private final GetAvailableRegionsController controller;

    @NotNull
    private final DeviceTime deviceTime;

    public RegionResourceImpl(@NotNull ControllerConfiguration controllerConfiguration, @NotNull DeviceTime deviceTime) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        this.deviceTime = deviceTime;
        this.controller = new GetAvailableRegionsController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.region_resource.RegionResource
    @NotNull
    public AvailableRegions getAvailableRegions(@Nullable RegionLevel level, @Nullable String parentRegionId, boolean includeParentRegion) {
        f0<Region[]> f0VarExecute = this.controller.execute(new AvailableRegionsParameters(level, parentRegionId, includeParentRegion));
        DeviceTime deviceTime = this.deviceTime;
        Date date = ResultKt.get2xxServerDateTime(f0VarExecute, deviceTime, deviceTime.getTime());
        Region[] regionArr = (Region[]) f0VarExecute.c();
        if (regionArr == null) {
            regionArr = new Region[0];
        }
        return new AvailableRegions(date, regionArr);
    }
}
