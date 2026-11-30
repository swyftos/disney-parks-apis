package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f;
import androidx.room.f0;
import androidx.room.o0;
import androidx.room.r;
import b9.a;
import b9.b;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao_Impl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import f9.t;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k9.c;
import k9.d;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public final class LocationRegionsDatabase_Impl extends LocationRegionsDatabase {
    private volatile GuestLocationsDao _guestLocationsDao;
    private volatile RegionsDao _regionsDao;

    public void clearAllTables() {
        boolean zH;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `region_table`");
            } else {
                writableDatabase.G0("DELETE FROM `region_table`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `guest_location_table`");
            } else {
                writableDatabase.G0("DELETE FROM `guest_location_table`");
            }
            super.setTransactionSuccessful();
            if (zH) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.T1("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.h()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                } else {
                    writableDatabase.G0("VACUUM");
                }
            }
        }
    }

    protected r createInvalidationTracker() {
        return new r(this, new HashMap(0), new HashMap(0), new String[]{"region_table", "guest_location_table"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new o0.b(3) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase_Impl.1
            public void createAllTables(c cVar) {
                boolean z = cVar instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `region_table` (`region_id` TEXT NOT NULL, `region_name` TEXT NOT NULL, `service_time_stamp` INTEGER NOT NULL, `abandonTimeoutMinutes` INTEGER NOT NULL, `capacity` INTEGER NOT NULL, `distance` REAL NOT NULL, `geo_polygon` TEXT NOT NULL, `guest_entrance` TEXT, `parent_region_ids` TEXT NOT NULL, `region_beacon_data` TEXT NOT NULL, `region_level` TEXT NOT NULL, `source_id` TEXT, `third_party_identifiers` TEXT, `monitoring_policy_precision` TEXT, `custom_monitoring_policy` TEXT, PRIMARY KEY(`region_id`))");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS `region_table` (`region_id` TEXT NOT NULL, `region_name` TEXT NOT NULL, `service_time_stamp` INTEGER NOT NULL, `abandonTimeoutMinutes` INTEGER NOT NULL, `capacity` INTEGER NOT NULL, `distance` REAL NOT NULL, `geo_polygon` TEXT NOT NULL, `guest_entrance` TEXT, `parent_region_ids` TEXT NOT NULL, `region_beacon_data` TEXT NOT NULL, `region_level` TEXT NOT NULL, `source_id` TEXT, `third_party_identifiers` TEXT, `monitoring_policy_precision` TEXT, `custom_monitoring_policy` TEXT, PRIMARY KEY(`region_id`))");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `guest_location_table` (`uuid` TEXT NOT NULL, `guest_id` TEXT NOT NULL, `guest_id_type` TEXT NOT NULL, `accuracy_in_meters` REAL NOT NULL, `altitude_in_meters` REAL NOT NULL, `encrypted_coordinates` TEXT NOT NULL, `course_in_degrees_from_north` REAL NOT NULL, `event_timestamp` INTEGER NOT NULL, `speed_in_meters_per_second` REAL NOT NULL, `gps_point_type` TEXT NOT NULL, `vertical_accuracy_in_meters` INTEGER NOT NULL, `user` TEXT, `user_type` TEXT, PRIMARY KEY(`uuid`))");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS `guest_location_table` (`uuid` TEXT NOT NULL, `guest_id` TEXT NOT NULL, `guest_id_type` TEXT NOT NULL, `accuracy_in_meters` REAL NOT NULL, `altitude_in_meters` REAL NOT NULL, `encrypted_coordinates` TEXT NOT NULL, `course_in_degrees_from_north` REAL NOT NULL, `event_timestamp` INTEGER NOT NULL, `speed_in_meters_per_second` REAL NOT NULL, `gps_point_type` TEXT NOT NULL, `vertical_accuracy_in_meters` INTEGER NOT NULL, `user` TEXT, `user_type` TEXT, PRIMARY KEY(`uuid`))");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_guest_location_table_event_timestamp` ON `guest_location_table` (`event_timestamp`)");
                } else {
                    cVar.G0("CREATE UNIQUE INDEX IF NOT EXISTS `index_guest_location_table_event_timestamp` ON `guest_location_table` (`event_timestamp`)");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '36bffbedd3fba4bfa54d148e1b48eb41')");
                } else {
                    cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '36bffbedd3fba4bfa54d148e1b48eb41')");
                }
            }

            public void dropAllTables(c cVar) {
                boolean z = cVar instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `region_table`");
                } else {
                    cVar.G0("DROP TABLE IF EXISTS `region_table`");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `guest_location_table`");
                } else {
                    cVar.G0("DROP TABLE IF EXISTS `guest_location_table`");
                }
                if (((f0) LocationRegionsDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.get(i)).d(cVar);
                    }
                }
            }

            public void onCreate(c cVar) {
                if (((f0) LocationRegionsDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                    }
                }
            }

            public void onOpen(c cVar) {
                ((f0) LocationRegionsDatabase_Impl.this).mDatabase = cVar;
                LocationRegionsDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (((f0) LocationRegionsDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) LocationRegionsDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                    }
                }
            }

            public void onPostMigrate(c cVar) {
            }

            public void onPreMigrate(c cVar) {
                f9.c.b(cVar);
            }

            public o0.c onValidateSchema(c cVar) {
                HashMap map = new HashMap(15);
                map.put("region_id", new t.a("region_id", "TEXT", true, 1, (String) null, 1));
                map.put("region_name", new t.a("region_name", "TEXT", true, 0, (String) null, 1));
                map.put("service_time_stamp", new t.a("service_time_stamp", "INTEGER", true, 0, (String) null, 1));
                map.put("abandonTimeoutMinutes", new t.a("abandonTimeoutMinutes", "INTEGER", true, 0, (String) null, 1));
                map.put("capacity", new t.a("capacity", "INTEGER", true, 0, (String) null, 1));
                map.put("distance", new t.a("distance", "REAL", true, 0, (String) null, 1));
                map.put("geo_polygon", new t.a("geo_polygon", "TEXT", true, 0, (String) null, 1));
                map.put("guest_entrance", new t.a("guest_entrance", "TEXT", false, 0, (String) null, 1));
                map.put("parent_region_ids", new t.a("parent_region_ids", "TEXT", true, 0, (String) null, 1));
                map.put("region_beacon_data", new t.a("region_beacon_data", "TEXT", true, 0, (String) null, 1));
                map.put("region_level", new t.a("region_level", "TEXT", true, 0, (String) null, 1));
                map.put("source_id", new t.a("source_id", "TEXT", false, 0, (String) null, 1));
                map.put("third_party_identifiers", new t.a("third_party_identifiers", "TEXT", false, 0, (String) null, 1));
                map.put("monitoring_policy_precision", new t.a("monitoring_policy_precision", "TEXT", false, 0, (String) null, 1));
                map.put("custom_monitoring_policy", new t.a("custom_monitoring_policy", "TEXT", false, 0, (String) null, 1));
                t tVar = new t("region_table", map, new HashSet(0), new HashSet(0));
                t tVarA = t.a(cVar, "region_table");
                if (!tVar.equals(tVarA)) {
                    return new o0.c(false, "region_table(com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
                }
                HashMap map2 = new HashMap(13);
                map2.put("uuid", new t.a("uuid", "TEXT", true, 1, (String) null, 1));
                map2.put("guest_id", new t.a("guest_id", "TEXT", true, 0, (String) null, 1));
                map2.put("guest_id_type", new t.a("guest_id_type", "TEXT", true, 0, (String) null, 1));
                map2.put("accuracy_in_meters", new t.a("accuracy_in_meters", "REAL", true, 0, (String) null, 1));
                map2.put("altitude_in_meters", new t.a("altitude_in_meters", "REAL", true, 0, (String) null, 1));
                map2.put("encrypted_coordinates", new t.a("encrypted_coordinates", "TEXT", true, 0, (String) null, 1));
                map2.put("course_in_degrees_from_north", new t.a("course_in_degrees_from_north", "REAL", true, 0, (String) null, 1));
                map2.put("event_timestamp", new t.a("event_timestamp", "INTEGER", true, 0, (String) null, 1));
                map2.put("speed_in_meters_per_second", new t.a("speed_in_meters_per_second", "REAL", true, 0, (String) null, 1));
                map2.put("gps_point_type", new t.a("gps_point_type", "TEXT", true, 0, (String) null, 1));
                map2.put("vertical_accuracy_in_meters", new t.a("vertical_accuracy_in_meters", "INTEGER", true, 0, (String) null, 1));
                map2.put("user", new t.a("user", "TEXT", false, 0, (String) null, 1));
                map2.put("user_type", new t.a("user_type", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new t.d("index_guest_location_table_event_timestamp", true, Arrays.asList("event_timestamp"), Arrays.asList("ASC")));
                t tVar2 = new t("guest_location_table", map2, hashSet, hashSet2);
                t tVarA2 = t.a(cVar, "guest_location_table");
                if (tVar2.equals(tVarA2)) {
                    return new o0.c(true, (String) null);
                }
                return new o0.c(false, "guest_location_table(com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
            }
        }, "36bffbedd3fba4bfa54d148e1b48eb41", "fcc6198483f888424f1a7c9c840e23a5")).b());
    }

    public List<b> getAutoMigrations(Map<Class<? extends a>, a> map) {
        return Arrays.asList(new b[0]);
    }

    public Set<Class<? extends a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(GuestLocationsDao.class, GuestLocationsDao_Impl.getRequiredConverters());
        map.put(RegionsDao.class, RegionsDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase
    public GuestLocationsDao guestLocationsDao() {
        GuestLocationsDao guestLocationsDao;
        if (this._guestLocationsDao != null) {
            return this._guestLocationsDao;
        }
        synchronized (this) {
            try {
                if (this._guestLocationsDao == null) {
                    this._guestLocationsDao = new GuestLocationsDao_Impl(this);
                }
                guestLocationsDao = this._guestLocationsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return guestLocationsDao;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase
    public RegionsDao regionsDao() {
        RegionsDao regionsDao;
        if (this._regionsDao != null) {
            return this._regionsDao;
        }
        synchronized (this) {
            try {
                if (this._regionsDao == null) {
                    this._regionsDao = new RegionsDao_Impl(this);
                }
                regionsDao = this._regionsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return regionsDao;
    }
}
