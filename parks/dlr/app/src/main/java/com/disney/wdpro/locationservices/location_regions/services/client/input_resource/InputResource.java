package com.disney.wdpro.locationservices.location_regions.services.client.input_resource;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadGeofenceEventRequest;
import com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource.UploadSingleGuestGPSLocationsRequest;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResource;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;", "request", "Lcom/disney/wdpro/httpclient/f0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "uploadSingleGuestGPSLocations", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadSingleGuestGPSLocationsRequest;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;", "uploadGeofenceEvent", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;)Lcom/disney/wdpro/httpclient/f0;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface InputResource {
    @NotNull
    f0<Unit> uploadGeofenceEvent(@NotNull UploadGeofenceEventRequest request);

    @NotNull
    f0<Unit> uploadSingleGuestGPSLocations(@NotNull UploadSingleGuestGPSLocationsRequest request);
}
