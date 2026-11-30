package com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0017J\u0016\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\u000b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\r\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H'J\b\u0010\r\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/dao/DisneyGeofenceDao;", C4Constants.LogDomain.DEFAULT, "getAll", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/entity/DisneyGeofenceEntity;", "upsert", C4Constants.LogDomain.DEFAULT, "geofences", "insertAll", "update", "geofence", "updateAll", "delete", "deleteAll", "deleteByIds", "geofenceIds", C4Constants.LogDomain.DEFAULT, "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DisneyGeofenceDao {
    void delete(DisneyGeofenceEntity geofence);

    void deleteAll();

    void deleteAll(List<DisneyGeofenceEntity> geofences);

    void deleteByIds(List<String> geofenceIds);

    List<DisneyGeofenceEntity> getAll();

    void insertAll(List<DisneyGeofenceEntity> geofences);

    void update(DisneyGeofenceEntity geofence);

    void updateAll(List<DisneyGeofenceEntity> geofences);

    default void upsert(List<DisneyGeofenceEntity> geofences) {
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        deleteAll(geofences);
        insertAll(geofences);
    }
}
