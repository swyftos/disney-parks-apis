package com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "config", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "getRestRequestType", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "getRequestBody", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "parameters", "endpoint", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UploadSingleGuestGPSLocationsController extends BaseController<UploadSingleGuestGPSLocationsRequest, Unit> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadSingleGuestGPSLocationsController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public BaseController.RestRequestType<Unit> getRestRequestType() {
        return new BaseController.RestRequestType.Post(Unit.class);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public String endpoint(@NotNull UploadSingleGuestGPSLocationsRequest parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "inputs/gps";
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @Nullable
    public Object getRequestBody(@NotNull UploadSingleGuestGPSLocationsRequest parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return parameters.getRequestBody();
    }
}
