package com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0017J\u0016\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\u000b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\r\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H'J\b\u0010\r\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/dao/DisneyGeofenceDao;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAll", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/entity/DisneyGeofenceEntity;", "upsert", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geofences", "insertAll", "update", "geofence", "updateAll", "delete", "deleteAll", "deleteByIds", "geofenceIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyGeofenceDao {
    void delete(@NotNull DisneyGeofenceEntity geofence);

    void deleteAll();

    void deleteAll(@NotNull List<DisneyGeofenceEntity> geofences);

    void deleteByIds(@NotNull List<String> geofenceIds);

    @NotNull
    List<DisneyGeofenceEntity> getAll();

    void insertAll(@NotNull List<DisneyGeofenceEntity> geofences);

    void update(@NotNull DisneyGeofenceEntity geofence);

    void updateAll(@NotNull List<DisneyGeofenceEntity> geofences);

    default void upsert(@NotNull List<DisneyGeofenceEntity> geofences) {
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        deleteAll(geofences);
        insertAll(geofences);
    }
}
