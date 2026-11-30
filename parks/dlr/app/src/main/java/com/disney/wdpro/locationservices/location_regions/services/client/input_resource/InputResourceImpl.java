package com.disney.wdpro.locationservices.location_regions.services.client.input_resource;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadGeofenceEventController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadGeofenceEventRequest;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadSingleGuestGPSLocationsController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadSingleGuestGPSLocationsRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResource;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;", "request", "Lcom/disney/wdpro/httpclient/f0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "uploadSingleGuestGPSLocations", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;", "uploadGeofenceEvent", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsController;", "uploadGPSLocationsController", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsController;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventController;", "uploadGeofenceEventController", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventController;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InputResourceImpl implements InputResource {

    @NotNull
    private final UploadSingleGuestGPSLocationsController uploadGPSLocationsController;

    @NotNull
    private final UploadGeofenceEventController uploadGeofenceEventController;

    public InputResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.uploadGPSLocationsController = new UploadSingleGuestGPSLocationsController(controllerConfiguration);
        this.uploadGeofenceEventController = new UploadGeofenceEventController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.input_resource.InputResource
    @NotNull
    public f0<Unit> uploadGeofenceEvent(@NotNull UploadGeofenceEventRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.uploadGeofenceEventController.execute(request);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.input_resource.InputResource
    @NotNull
    public f0<Unit> uploadSingleGuestGPSLocations(@NotNull UploadSingleGuestGPSLocationsRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.uploadGPSLocationsController.execute(request);
    }
}
