package com.disney.wdpro.locationservices.location_regions.services.controllers.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigParams;", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "config", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "getRestRequestType", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "endpoint", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "parameters", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteConfigController extends BaseController<RemoteConfigParams, ClientConfig> {

    @NotNull
    private static final String HEADER_DEVICE_ID_KEY = "deviceId";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteConfigController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public BaseController.RestRequestType<ClientConfig> getRestRequestType() {
        return new BaseController.RestRequestType.Get(ClientConfig.class);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController
    @NotNull
    public String endpoint(@NotNull RemoteConfigParams parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        RemoteConfigParams.QueryParams queryParams = parameters.getQueryParams();
        return "config?manufacturer=" + queryParams.getManufacturer() + "&model=" + queryParams.getModel() + "&os=" + queryParams.getOs() + "&platform=" + queryParams.getPlatform() + "&source=" + queryParams.getSource() + "&version=" + queryParams.getVersion();
    }
}
