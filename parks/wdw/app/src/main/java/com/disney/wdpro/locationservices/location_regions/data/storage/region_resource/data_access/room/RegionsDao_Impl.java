package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPointData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.GeoPolygonData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionBeaconData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.RegionLevelData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientMonitoringPolicyPrecisionData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import m9.b;
import m9.c;
import r9.g;

/* JADX INFO: loaded from: classes5.dex */
public final class RegionsDao_Impl implements RegionsDao {
    private final f0 __db;
    private final i<RegionEntity> __deletionAdapterOfRegionEntity;
    private final k<RegionEntity> __insertionAdapterOfRegionEntity;
    private final v0 __preparedStmtOfDeleteAllRegions;
    private final i<RegionEntity> __updateAdapterOfRegionEntity;
    private final LocationCommonTypeConverters __locationCommonTypeConverters = new LocationCommonTypeConverters();
    private final RegionTypeConverters __regionTypeConverters = new RegionTypeConverters();

    public RegionsDao_Impl(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfRegionEntity = new k<RegionEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `region_table` (`region_id`,`region_name`,`service_time_stamp`,`abandonTimeoutMinutes`,`capacity`,`distance`,`geo_polygon`,`guest_entrance`,`parent_region_ids`,`region_beacon_data`,`region_level`,`source_id`,`third_party_identifiers`,`monitoring_policy_precision`,`custom_monitoring_policy`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            public void bind(g gVar, RegionEntity regionEntity) {
                if (regionEntity.getRegionId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, regionEntity.getRegionId());
                }
                if (regionEntity.getRegionName() == null) {
                    gVar.h(2);
                } else {
                    gVar.P(2, regionEntity.getRegionName());
                }
                gVar.f(3, RegionsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(regionEntity.getServiceTimeStamp()));
                gVar.f(4, regionEntity.getAbandonTimeoutMinutes());
                gVar.f(5, regionEntity.getCapacity());
                gVar.i(6, regionEntity.getDistance());
                String strFromGeoPolygonData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPolygonData(regionEntity.getGeoPolygon());
                if (strFromGeoPolygonData == null) {
                    gVar.h(7);
                } else {
                    gVar.P(7, strFromGeoPolygonData);
                }
                String strFromGeoPointData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPointData(regionEntity.getGuestEntrance());
                if (strFromGeoPointData == null) {
                    gVar.h(8);
                } else {
                    gVar.P(8, strFromGeoPointData);
                }
                String strFromListOfString = RegionsDao_Impl.this.__locationCommonTypeConverters.fromListOfString(regionEntity.getParentRegionIds());
                if (strFromListOfString == null) {
                    gVar.h(9);
                } else {
                    gVar.P(9, strFromListOfString);
                }
                String strFromRegionBeaconDataList = RegionsDao_Impl.this.__regionTypeConverters.fromRegionBeaconDataList(regionEntity.getRegionBeacons());
                if (strFromRegionBeaconDataList == null) {
                    gVar.h(10);
                } else {
                    gVar.P(10, strFromRegionBeaconDataList);
                }
                String strFromRegionLevelData = RegionsDao_Impl.this.__regionTypeConverters.fromRegionLevelData(regionEntity.getRegionLevel());
                if (strFromRegionLevelData == null) {
                    gVar.h(11);
                } else {
                    gVar.P(11, strFromRegionLevelData);
                }
                if (regionEntity.getSourceId() == null) {
                    gVar.h(12);
                } else {
                    gVar.P(12, regionEntity.getSourceId());
                }
                String strFromMap = RegionsDao_Impl.this.__locationCommonTypeConverters.fromMap(regionEntity.getThirdPartyIdentifiers());
                if (strFromMap == null) {
                    gVar.h(13);
                } else {
                    gVar.P(13, strFromMap);
                }
                String strFromMonitoringPolicyPrecision = RegionsDao_Impl.this.__regionTypeConverters.fromMonitoringPolicyPrecision(regionEntity.getMonitoringPolicyPrecision());
                if (strFromMonitoringPolicyPrecision == null) {
                    gVar.h(14);
                } else {
                    gVar.P(14, strFromMonitoringPolicyPrecision);
                }
                String strFromCustomMonitoringPolicy = RegionsDao_Impl.this.__regionTypeConverters.fromCustomMonitoringPolicy(regionEntity.getCustomMonitoringPolicy());
                if (strFromCustomMonitoringPolicy == null) {
                    gVar.h(15);
                } else {
                    gVar.P(15, strFromCustomMonitoringPolicy);
                }
            }
        };
        this.__deletionAdapterOfRegionEntity = new i<RegionEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `region_table` WHERE `region_id` = ?";
            }

            public void bind(g gVar, RegionEntity regionEntity) {
                if (regionEntity.getRegionId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, regionEntity.getRegionId());
                }
            }
        };
        this.__updateAdapterOfRegionEntity = new i<RegionEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `region_table` SET `region_id` = ?,`region_name` = ?,`service_time_stamp` = ?,`abandonTimeoutMinutes` = ?,`capacity` = ?,`distance` = ?,`geo_polygon` = ?,`guest_entrance` = ?,`parent_region_ids` = ?,`region_beacon_data` = ?,`region_level` = ?,`source_id` = ?,`third_party_identifiers` = ?,`monitoring_policy_precision` = ?,`custom_monitoring_policy` = ? WHERE `region_id` = ?";
            }

            public void bind(g gVar, RegionEntity regionEntity) {
                if (regionEntity.getRegionId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, regionEntity.getRegionId());
                }
                if (regionEntity.getRegionName() == null) {
                    gVar.h(2);
                } else {
                    gVar.P(2, regionEntity.getRegionName());
                }
                gVar.f(3, RegionsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(regionEntity.getServiceTimeStamp()));
                gVar.f(4, regionEntity.getAbandonTimeoutMinutes());
                gVar.f(5, regionEntity.getCapacity());
                gVar.i(6, regionEntity.getDistance());
                String strFromGeoPolygonData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPolygonData(regionEntity.getGeoPolygon());
                if (strFromGeoPolygonData == null) {
                    gVar.h(7);
                } else {
                    gVar.P(7, strFromGeoPolygonData);
                }
                String strFromGeoPointData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPointData(regionEntity.getGuestEntrance());
                if (strFromGeoPointData == null) {
                    gVar.h(8);
                } else {
                    gVar.P(8, strFromGeoPointData);
                }
                String strFromListOfString = RegionsDao_Impl.this.__locationCommonTypeConverters.fromListOfString(regionEntity.getParentRegionIds());
                if (strFromListOfString == null) {
                    gVar.h(9);
                } else {
                    gVar.P(9, strFromListOfString);
                }
                String strFromRegionBeaconDataList = RegionsDao_Impl.this.__regionTypeConverters.fromRegionBeaconDataList(regionEntity.getRegionBeacons());
                if (strFromRegionBeaconDataList == null) {
                    gVar.h(10);
                } else {
                    gVar.P(10, strFromRegionBeaconDataList);
                }
                String strFromRegionLevelData = RegionsDao_Impl.this.__regionTypeConverters.fromRegionLevelData(regionEntity.getRegionLevel());
                if (strFromRegionLevelData == null) {
                    gVar.h(11);
                } else {
                    gVar.P(11, strFromRegionLevelData);
                }
                if (regionEntity.getSourceId() == null) {
                    gVar.h(12);
                } else {
                    gVar.P(12, regionEntity.getSourceId());
                }
                String strFromMap = RegionsDao_Impl.this.__locationCommonTypeConverters.fromMap(regionEntity.getThirdPartyIdentifiers());
                if (strFromMap == null) {
                    gVar.h(13);
                } else {
                    gVar.P(13, strFromMap);
                }
                String strFromMonitoringPolicyPrecision = RegionsDao_Impl.this.__regionTypeConverters.fromMonitoringPolicyPrecision(regionEntity.getMonitoringPolicyPrecision());
                if (strFromMonitoringPolicyPrecision == null) {
                    gVar.h(14);
                } else {
                    gVar.P(14, strFromMonitoringPolicyPrecision);
                }
                String strFromCustomMonitoringPolicy = RegionsDao_Impl.this.__regionTypeConverters.fromCustomMonitoringPolicy(regionEntity.getCustomMonitoringPolicy());
                if (strFromCustomMonitoringPolicy == null) {
                    gVar.h(15);
                } else {
                    gVar.P(15, strFromCustomMonitoringPolicy);
                }
                if (regionEntity.getRegionId() == null) {
                    gVar.h(16);
                } else {
                    gVar.P(16, regionEntity.getRegionId());
                }
            }
        };
        this.__preparedStmtOfDeleteAllRegions = new v0(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.4
            public String createQuery() {
                return "DELETE FROM region_table";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void deleteAllRegions() {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteAllRegions.acquire();
        this.__db.beginTransaction();
        try {
            gVarAcquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllRegions.release(gVarAcquire);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void deleteRegion(RegionEntity regionEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfRegionEntity.handle(regionEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public List<RegionEntity> getAllRegions() throws Throwable {
        r0 r0Var;
        Cursor cursor;
        r0 r0VarA = r0.a("SELECT * FROM region_table", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorI = c.i(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorI, "region_id");
            int iD2 = b.d(cursorI, "region_name");
            int iD3 = b.d(cursorI, "service_time_stamp");
            int iD4 = b.d(cursorI, "abandonTimeoutMinutes");
            int iD5 = b.d(cursorI, "capacity");
            int iD6 = b.d(cursorI, "distance");
            int iD7 = b.d(cursorI, "geo_polygon");
            int iD8 = b.d(cursorI, "guest_entrance");
            int iD9 = b.d(cursorI, "parent_region_ids");
            int iD10 = b.d(cursorI, "region_beacon_data");
            int iD11 = b.d(cursorI, "region_level");
            int iD12 = b.d(cursorI, "source_id");
            int iD13 = b.d(cursorI, "third_party_identifiers");
            r0Var = r0VarA;
            try {
                int iD14 = b.d(cursorI, "monitoring_policy_precision");
                int iD15 = b.d(cursorI, "custom_monitoring_policy");
                int i = iD13;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.isNull(iD) ? null : cursorI.getString(iD);
                    String string2 = cursorI.isNull(iD2) ? null : cursorI.getString(iD2);
                    int i2 = iD;
                    Date dateFromTimestamp = this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorI.getLong(iD3)));
                    int i3 = cursorI.getInt(iD4);
                    int i4 = cursorI.getInt(iD5);
                    double d = cursorI.getDouble(iD6);
                    GeoPolygonData geoPolygonData = this.__regionTypeConverters.toGeoPolygonData(cursorI.isNull(iD7) ? null : cursorI.getString(iD7));
                    GeoPointData geoPointData = this.__regionTypeConverters.toGeoPointData(cursorI.isNull(iD8) ? null : cursorI.getString(iD8));
                    List<String> listOfString = this.__locationCommonTypeConverters.toListOfString(cursorI.isNull(iD9) ? null : cursorI.getString(iD9));
                    List<RegionBeaconData> regionBeaconDataList = this.__regionTypeConverters.toRegionBeaconDataList(cursorI.isNull(iD10) ? null : cursorI.getString(iD10));
                    RegionLevelData regionLevelData = this.__regionTypeConverters.toRegionLevelData(cursorI.isNull(iD11) ? null : cursorI.getString(iD11));
                    String string3 = cursorI.isNull(iD12) ? null : cursorI.getString(iD12);
                    int i5 = i;
                    i = i5;
                    Map<String, String> map = this.__locationCommonTypeConverters.toMap(cursorI.isNull(i5) ? null : cursorI.getString(i5));
                    int i6 = iD14;
                    iD14 = i6;
                    ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision = this.__regionTypeConverters.toMonitoringPolicyPrecision(cursorI.isNull(i6) ? null : cursorI.getString(i6));
                    int i7 = iD15;
                    cursor = cursorI;
                    try {
                        arrayList.add(new RegionEntity(string, string2, dateFromTimestamp, i3, i4, d, geoPolygonData, geoPointData, listOfString, regionBeaconDataList, regionLevelData, string3, map, monitoringPolicyPrecision, this.__regionTypeConverters.toCustomMonitoringPolicy(cursorI.isNull(i7) ? null : cursorI.getString(i7))));
                        cursorI = cursor;
                        iD15 = i7;
                        iD = i2;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorI;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void insertAllRegions(List<RegionEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRegionEntity.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void insertOrReplaceAllRegions(List<RegionEntity> list) {
        this.__db.beginTransaction();
        try {
            super.insertOrReplaceAllRegions(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void updateAllRegions(List<RegionEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfRegionEntity.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao
    public void updateRegion(RegionEntity regionEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfRegionEntity.handle(regionEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
