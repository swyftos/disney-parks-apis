package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;", "guestLocationsDao", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;", "regionsDao", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class LocationRegionsDatabase extends f0 {
    public static final String DB_NAME = "location_regions.db";

    public abstract GuestLocationsDao guestLocationsDao();

    public abstract RegionsDao regionsDao();
}
