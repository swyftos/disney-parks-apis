package com.disney.wdpro.locationservices.location_regions.services.controllers.region_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.enums.RegionLevel;
import com.disney.wdpro.locationservices.location_regions.services.models.Region;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/region_resource/GetAvailableRegionsController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/region_resource/AvailableRegionsParameters;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/models/Region;", "config", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "getRestRequestType", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "endpoint", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "parameters", "getQueryParametersMap", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetAvailableRegionsController extends BaseController<AvailableRegionsParameters, Region[]> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAvailableRegionsController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public BaseController.RestRequestType<Region[]> getRestRequestType() {
        return new BaseController.RestRequestType.Get(Region[].class);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public String endpoint(@NotNull AvailableRegionsParameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "geo/region";
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public Map<String, String> getQueryParametersMap(@NotNull AvailableRegionsParameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RegionLevel regionLevel = parameters.getRegionLevel();
        if (regionLevel != null) {
            linkedHashMap.put("regionLevel", regionLevel.toString());
        }
        String parentRegionId = parameters.getParentRegionId();
        if (parentRegionId != null) {
            linkedHashMap.put("parentRegionId", parentRegionId);
        }
        if (parameters.getIncludeParentRegion()) {
            linkedHashMap.put("includeParentRegion", "true");
        }
        return linkedHashMap;
    }
}
