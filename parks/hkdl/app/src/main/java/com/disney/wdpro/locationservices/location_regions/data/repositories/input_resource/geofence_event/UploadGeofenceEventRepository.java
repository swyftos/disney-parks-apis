package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.BaseRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.model.UploadGeofenceEventRequestParams;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseServiceResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/UploadGeofenceEventRepository;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/geofence_event/model/UploadGeofenceEventRequestParams;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface UploadGeofenceEventRepository extends BaseRepository<UploadGeofenceEventRequestParams, BaseServiceResponse> {
}
