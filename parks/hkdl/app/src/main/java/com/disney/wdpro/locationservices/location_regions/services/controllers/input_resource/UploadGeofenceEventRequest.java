package com.disney.wdpro.locationservices.location_regions.services.controllers.input_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.services.models.input.GeofenceEventPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/input_resource/UploadGeofenceEventRequest;", C4Constants.LogDomain.DEFAULT, "requestBody", "Lcom/disney/wdpro/locationservices/location_regions/services/models/input/GeofenceEventPayload;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/models/input/GeofenceEventPayload;)V", "getRequestBody", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/input/GeofenceEventPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UploadGeofenceEventRequest {
    private final GeofenceEventPayload requestBody;

    public UploadGeofenceEventRequest(GeofenceEventPayload geofenceEventPayload) {
        Intrinsics.checkNotNullParameter(geofenceEventPayload, "requestBody");
        this.requestBody = geofenceEventPayload;
    }

    public static /* synthetic */ UploadGeofenceEventRequest copy$default(UploadGeofenceEventRequest uploadGeofenceEventRequest, GeofenceEventPayload geofenceEventPayload, int i, Object obj) {
        if ((i & 1) != 0) {
            geofenceEventPayload = uploadGeofenceEventRequest.requestBody;
        }
        return uploadGeofenceEventRequest.copy(geofenceEventPayload);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofenceEventPayload getRequestBody() {
        return this.requestBody;
    }

    public final UploadGeofenceEventRequest copy(GeofenceEventPayload requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        return new UploadGeofenceEventRequest(requestBody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UploadGeofenceEventRequest) && Intrinsics.areEqual(this.requestBody, ((UploadGeofenceEventRequest) other).requestBody);
    }

    public final GeofenceEventPayload getRequestBody() {
        return this.requestBody;
    }

    public int hashCode() {
        return this.requestBody.hashCode();
    }

    public String toString() {
        return "UploadGeofenceEventRequest(requestBody=" + this.requestBody + ")";
    }
}
