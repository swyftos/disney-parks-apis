package com.disney.wdpro.locationservices.location_regions.data.repositories.common.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCoordinates", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPointDTO;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GeoPointDTOKt {
    public static final Coordinates toCoordinates(GeoPointDTO geoPointDTO) {
        Intrinsics.checkNotNullParameter(geoPointDTO, "<this>");
        if (geoPointDTO.getCoordinates().size() < 2) {
            return null;
        }
        return new Coordinates(((Number) CollectionsKt.last(geoPointDTO.getCoordinates())).doubleValue(), ((Number) CollectionsKt.first(geoPointDTO.getCoordinates())).doubleValue());
    }
}
