package com.disney.wdpro.locationservices.location_core.geofence.storage.room;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f;
import androidx.room.f0;
import androidx.room.o0;
import androidx.room.r;
import b9.a;
import b9.b;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl;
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
public final class DisneyGeofenceDatabase_Impl extends DisneyGeofenceDatabase {
    private volatile DisneyGeofenceDao _disneyGeofenceDao;

    public void clearAllTables() {
        boolean zH;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `geofence_table`");
            } else {
                writableDatabase.G0("DELETE FROM `geofence_table`");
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
        return new r(this, new HashMap(0), new HashMap(0), new String[]{"geofence_table"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new o0.b(1) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase_Impl.1
            public void createAllTables(c cVar) {
                boolean z = cVar instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `geofence_table` (`id` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `radius` REAL NOT NULL, `transition_types` TEXT NOT NULL, PRIMARY KEY(`id`))");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS `geofence_table` (`id` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `radius` REAL NOT NULL, `transition_types` TEXT NOT NULL, PRIMARY KEY(`id`))");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3de84e454e8ccc2637140d035061d82b')");
                } else {
                    cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3de84e454e8ccc2637140d035061d82b')");
                }
            }

            public void dropAllTables(c cVar) {
                if (cVar instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `geofence_table`");
                } else {
                    cVar.G0("DROP TABLE IF EXISTS `geofence_table`");
                }
                if (((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.get(i)).d(cVar);
                    }
                }
            }

            public void onCreate(c cVar) {
                if (((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                    }
                }
            }

            public void onOpen(c cVar) {
                ((f0) DisneyGeofenceDatabase_Impl.this).mDatabase = cVar;
                DisneyGeofenceDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) DisneyGeofenceDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                    }
                }
            }

            public void onPostMigrate(c cVar) {
            }

            public void onPreMigrate(c cVar) {
                f9.c.b(cVar);
            }

            public o0.c onValidateSchema(c cVar) {
                HashMap map = new HashMap(5);
                map.put(MethodChannelParams.ID, new t.a(MethodChannelParams.ID, "TEXT", true, 1, (String) null, 1));
                map.put("latitude", new t.a("latitude", "REAL", true, 0, (String) null, 1));
                map.put("longitude", new t.a("longitude", "REAL", true, 0, (String) null, 1));
                map.put("radius", new t.a("radius", "REAL", true, 0, (String) null, 1));
                map.put("transition_types", new t.a("transition_types", "TEXT", true, 0, (String) null, 1));
                t tVar = new t("geofence_table", map, new HashSet(0), new HashSet(0));
                t tVarA = t.a(cVar, "geofence_table");
                if (tVar.equals(tVarA)) {
                    return new o0.c(true, (String) null);
                }
                return new o0.c(false, "geofence_table(com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
        }, "3de84e454e8ccc2637140d035061d82b", "7494d0566c9de933a1d29a625cba251a")).b());
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase
    public DisneyGeofenceDao geofencesDao() {
        DisneyGeofenceDao disneyGeofenceDao;
        if (this._disneyGeofenceDao != null) {
            return this._disneyGeofenceDao;
        }
        synchronized (this) {
            try {
                if (this._disneyGeofenceDao == null) {
                    this._disneyGeofenceDao = new DisneyGeofenceDao_Impl(this);
                }
                disneyGeofenceDao = this._disneyGeofenceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return disneyGeofenceDao;
    }

    public List<b> getAutoMigrations(Map<Class<? extends a>, a> map) {
        return Arrays.asList(new b[0]);
    }

    public Set<Class<? extends a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(DisneyGeofenceDao.class, DisneyGeofenceDao_Impl.getRequiredConverters());
        return map;
    }
}
