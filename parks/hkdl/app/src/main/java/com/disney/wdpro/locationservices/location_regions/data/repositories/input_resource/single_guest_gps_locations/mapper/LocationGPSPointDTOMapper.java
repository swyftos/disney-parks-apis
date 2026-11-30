package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper;

import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointTypeDTO;
import java.util.Date;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/LocationGPSPointDTOMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/GuestLocation;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", "<init>", "()V", "map", "input", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationGPSPointDTOMapper implements Mapper<GuestLocation, GPSPointDTO> {
    @Inject
    public LocationGPSPointDTOMapper() {
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public GPSPointDTO map(GuestLocation input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Location location = input.getLocation();
        int verticalAccuracyMeters = (int) location.getVerticalAccuracyMeters();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new GPSPointDTO(string, input.getGuestId(), input.getGuestIDTypeDTO(), location.getAccuracy(), (float) location.getAltitude(), new Coordinates(location.getLatitude(), location.getLongitude()), location.getBearing(), new Date(location.getTime()), location.getSpeed(), GPSPointTypeDTO.GPS, verticalAccuracyMeters);
    }
}
