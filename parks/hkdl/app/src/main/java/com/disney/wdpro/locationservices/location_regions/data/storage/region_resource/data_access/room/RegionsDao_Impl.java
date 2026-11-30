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
import f9.b;
import f9.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import k9.g;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
                    gVar.p(1);
                } else {
                    gVar.L(1, regionEntity.getRegionId());
                }
                if (regionEntity.getRegionName() == null) {
                    gVar.p(2);
                } else {
                    gVar.L(2, regionEntity.getRegionName());
                }
                gVar.d(3, RegionsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(regionEntity.getServiceTimeStamp()));
                gVar.d(4, regionEntity.getAbandonTimeoutMinutes());
                gVar.d(5, regionEntity.getCapacity());
                gVar.I0(6, regionEntity.getDistance());
                String strFromGeoPolygonData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPolygonData(regionEntity.getGeoPolygon());
                if (strFromGeoPolygonData == null) {
                    gVar.p(7);
                } else {
                    gVar.L(7, strFromGeoPolygonData);
                }
                String strFromGeoPointData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPointData(regionEntity.getGuestEntrance());
                if (strFromGeoPointData == null) {
                    gVar.p(8);
                } else {
                    gVar.L(8, strFromGeoPointData);
                }
                String strFromListOfString = RegionsDao_Impl.this.__locationCommonTypeConverters.fromListOfString(regionEntity.getParentRegionIds());
                if (strFromListOfString == null) {
                    gVar.p(9);
                } else {
                    gVar.L(9, strFromListOfString);
                }
                String strFromRegionBeaconDataList = RegionsDao_Impl.this.__regionTypeConverters.fromRegionBeaconDataList(regionEntity.getRegionBeacons());
                if (strFromRegionBeaconDataList == null) {
                    gVar.p(10);
                } else {
                    gVar.L(10, strFromRegionBeaconDataList);
                }
                String strFromRegionLevelData = RegionsDao_Impl.this.__regionTypeConverters.fromRegionLevelData(regionEntity.getRegionLevel());
                if (strFromRegionLevelData == null) {
                    gVar.p(11);
                } else {
                    gVar.L(11, strFromRegionLevelData);
                }
                if (regionEntity.getSourceId() == null) {
                    gVar.p(12);
                } else {
                    gVar.L(12, regionEntity.getSourceId());
                }
                String strFromMap = RegionsDao_Impl.this.__locationCommonTypeConverters.fromMap(regionEntity.getThirdPartyIdentifiers());
                if (strFromMap == null) {
                    gVar.p(13);
                } else {
                    gVar.L(13, strFromMap);
                }
                String strFromMonitoringPolicyPrecision = RegionsDao_Impl.this.__regionTypeConverters.fromMonitoringPolicyPrecision(regionEntity.getMonitoringPolicyPrecision());
                if (strFromMonitoringPolicyPrecision == null) {
                    gVar.p(14);
                } else {
                    gVar.L(14, strFromMonitoringPolicyPrecision);
                }
                String strFromCustomMonitoringPolicy = RegionsDao_Impl.this.__regionTypeConverters.fromCustomMonitoringPolicy(regionEntity.getCustomMonitoringPolicy());
                if (strFromCustomMonitoringPolicy == null) {
                    gVar.p(15);
                } else {
                    gVar.L(15, strFromCustomMonitoringPolicy);
                }
            }
        };
        this.__deletionAdapterOfRegionEntity = new i<RegionEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `region_table` WHERE `region_id` = ?";
            }

            public void bind(g gVar, RegionEntity regionEntity) {
                if (regionEntity.getRegionId() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, regionEntity.getRegionId());
                }
            }
        };
        this.__updateAdapterOfRegionEntity = new i<RegionEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `region_table` SET `region_id` = ?,`region_name` = ?,`service_time_stamp` = ?,`abandonTimeoutMinutes` = ?,`capacity` = ?,`distance` = ?,`geo_polygon` = ?,`guest_entrance` = ?,`parent_region_ids` = ?,`region_beacon_data` = ?,`region_level` = ?,`source_id` = ?,`third_party_identifiers` = ?,`monitoring_policy_precision` = ?,`custom_monitoring_policy` = ? WHERE `region_id` = ?";
            }

            public void bind(g gVar, RegionEntity regionEntity) {
                if (regionEntity.getRegionId() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, regionEntity.getRegionId());
                }
                if (regionEntity.getRegionName() == null) {
                    gVar.p(2);
                } else {
                    gVar.L(2, regionEntity.getRegionName());
                }
                gVar.d(3, RegionsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(regionEntity.getServiceTimeStamp()));
                gVar.d(4, regionEntity.getAbandonTimeoutMinutes());
                gVar.d(5, regionEntity.getCapacity());
                gVar.I0(6, regionEntity.getDistance());
                String strFromGeoPolygonData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPolygonData(regionEntity.getGeoPolygon());
                if (strFromGeoPolygonData == null) {
                    gVar.p(7);
                } else {
                    gVar.L(7, strFromGeoPolygonData);
                }
                String strFromGeoPointData = RegionsDao_Impl.this.__regionTypeConverters.fromGeoPointData(regionEntity.getGuestEntrance());
                if (strFromGeoPointData == null) {
                    gVar.p(8);
                } else {
                    gVar.L(8, strFromGeoPointData);
                }
                String strFromListOfString = RegionsDao_Impl.this.__locationCommonTypeConverters.fromListOfString(regionEntity.getParentRegionIds());
                if (strFromListOfString == null) {
                    gVar.p(9);
                } else {
                    gVar.L(9, strFromListOfString);
                }
                String strFromRegionBeaconDataList = RegionsDao_Impl.this.__regionTypeConverters.fromRegionBeaconDataList(regionEntity.getRegionBeacons());
                if (strFromRegionBeaconDataList == null) {
                    gVar.p(10);
                } else {
                    gVar.L(10, strFromRegionBeaconDataList);
                }
                String strFromRegionLevelData = RegionsDao_Impl.this.__regionTypeConverters.fromRegionLevelData(regionEntity.getRegionLevel());
                if (strFromRegionLevelData == null) {
                    gVar.p(11);
                } else {
                    gVar.L(11, strFromRegionLevelData);
                }
                if (regionEntity.getSourceId() == null) {
                    gVar.p(12);
                } else {
                    gVar.L(12, regionEntity.getSourceId());
                }
                String strFromMap = RegionsDao_Impl.this.__locationCommonTypeConverters.fromMap(regionEntity.getThirdPartyIdentifiers());
                if (strFromMap == null) {
                    gVar.p(13);
                } else {
                    gVar.L(13, strFromMap);
                }
                String strFromMonitoringPolicyPrecision = RegionsDao_Impl.this.__regionTypeConverters.fromMonitoringPolicyPrecision(regionEntity.getMonitoringPolicyPrecision());
                if (strFromMonitoringPolicyPrecision == null) {
                    gVar.p(14);
                } else {
                    gVar.L(14, strFromMonitoringPolicyPrecision);
                }
                String strFromCustomMonitoringPolicy = RegionsDao_Impl.this.__regionTypeConverters.fromCustomMonitoringPolicy(regionEntity.getCustomMonitoringPolicy());
                if (strFromCustomMonitoringPolicy == null) {
                    gVar.p(15);
                } else {
                    gVar.L(15, strFromCustomMonitoringPolicy);
                }
                if (regionEntity.getRegionId() == null) {
                    gVar.p(16);
                } else {
                    gVar.L(16, regionEntity.getRegionId());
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
            gVarAcquire.r();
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
        r0 r0VarF = r0.f("SELECT * FROM region_table", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorG = c.g(this.__db, r0VarF, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorG, "region_id");
            int iD2 = b.d(cursorG, "region_name");
            int iD3 = b.d(cursorG, "service_time_stamp");
            int iD4 = b.d(cursorG, "abandonTimeoutMinutes");
            int iD5 = b.d(cursorG, "capacity");
            int iD6 = b.d(cursorG, "distance");
            int iD7 = b.d(cursorG, "geo_polygon");
            int iD8 = b.d(cursorG, "guest_entrance");
            int iD9 = b.d(cursorG, "parent_region_ids");
            int iD10 = b.d(cursorG, "region_beacon_data");
            int iD11 = b.d(cursorG, "region_level");
            int iD12 = b.d(cursorG, "source_id");
            int iD13 = b.d(cursorG, "third_party_identifiers");
            r0Var = r0VarF;
            try {
                int iD14 = b.d(cursorG, "monitoring_policy_precision");
                int iD15 = b.d(cursorG, "custom_monitoring_policy");
                int i = iD13;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.isNull(iD) ? null : cursorG.getString(iD);
                    String string2 = cursorG.isNull(iD2) ? null : cursorG.getString(iD2);
                    int i2 = iD;
                    Date dateFromTimestamp = this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorG.getLong(iD3)));
                    int i3 = cursorG.getInt(iD4);
                    int i4 = cursorG.getInt(iD5);
                    double d = cursorG.getDouble(iD6);
                    GeoPolygonData geoPolygonData = this.__regionTypeConverters.toGeoPolygonData(cursorG.isNull(iD7) ? null : cursorG.getString(iD7));
                    GeoPointData geoPointData = this.__regionTypeConverters.toGeoPointData(cursorG.isNull(iD8) ? null : cursorG.getString(iD8));
                    List<String> listOfString = this.__locationCommonTypeConverters.toListOfString(cursorG.isNull(iD9) ? null : cursorG.getString(iD9));
                    List<RegionBeaconData> regionBeaconDataList = this.__regionTypeConverters.toRegionBeaconDataList(cursorG.isNull(iD10) ? null : cursorG.getString(iD10));
                    RegionLevelData regionLevelData = this.__regionTypeConverters.toRegionLevelData(cursorG.isNull(iD11) ? null : cursorG.getString(iD11));
                    String string3 = cursorG.isNull(iD12) ? null : cursorG.getString(iD12);
                    int i5 = i;
                    i = i5;
                    Map<String, String> map = this.__locationCommonTypeConverters.toMap(cursorG.isNull(i5) ? null : cursorG.getString(i5));
                    int i6 = iD14;
                    iD14 = i6;
                    ClientMonitoringPolicyPrecisionData monitoringPolicyPrecision = this.__regionTypeConverters.toMonitoringPolicyPrecision(cursorG.isNull(i6) ? null : cursorG.getString(i6));
                    int i7 = iD15;
                    cursor = cursorG;
                    try {
                        arrayList.add(new RegionEntity(string, string2, dateFromTimestamp, i3, i4, d, geoPolygonData, geoPointData, listOfString, regionBeaconDataList, regionLevelData, string3, map, monitoringPolicyPrecision, this.__regionTypeConverters.toCustomMonitoringPolicy(cursorG.isNull(i7) ? null : cursorG.getString(i7))));
                        cursorG = cursor;
                        iD15 = i7;
                        iD = i2;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorG;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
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
