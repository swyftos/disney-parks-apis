package com.disney.wdpro.locationservices.location_core.geofence.storage.room;

import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/DisneyGeofenceDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/dao/DisneyGeofenceDao;", "geofencesDao", "()Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/dao/DisneyGeofenceDao;", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class DisneyGeofenceDatabase extends f0 {
    public static final String DB_NAME = "location_core_geofences.db";

    public abstract DisneyGeofenceDao geofencesDao();
}
