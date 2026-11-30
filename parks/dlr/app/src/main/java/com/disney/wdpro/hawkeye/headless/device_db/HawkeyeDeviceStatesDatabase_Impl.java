package com.disney.wdpro.hawkeye.headless.device_db;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f;
import androidx.room.f0;
import androidx.room.o0;
import androidx.room.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m9.t;
import r9.d;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Instrumented
public final class HawkeyeDeviceStatesDatabase_Impl extends HawkeyeDeviceStatesDatabase {
    private volatile com.disney.wdpro.hawkeye.headless.device_db.handshake.b _hawkeyeDeviceHandshakeInformationDAO;
    private volatile b _hawkeyeDeviceStateDao;

    @Instrumented
    class a extends o0.b {
        a(int i) {
            super(i);
        }

        public void createAllTables(r9.c cVar) {
            boolean z = cVar instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `device_state` (`vid` TEXT NOT NULL, `address` TEXT NOT NULL, `device_token_expiration` INTEGER NOT NULL, `device_token_needs_refresh` INTEGER NOT NULL, `server_token_expiration` INTEGER, PRIMARY KEY(`vid`))");
            } else {
                cVar.G0("CREATE TABLE IF NOT EXISTS `device_state` (`vid` TEXT NOT NULL, `address` TEXT NOT NULL, `device_token_expiration` INTEGER NOT NULL, `device_token_needs_refresh` INTEGER NOT NULL, `server_token_expiration` INTEGER, PRIMARY KEY(`vid`))");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `handshake_info` (`address` TEXT NOT NULL, `vid` TEXT NOT NULL, `endpoint_id` TEXT NOT NULL, `mtu` INTEGER NOT NULL, `max_transaction_size` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
            } else {
                cVar.G0("CREATE TABLE IF NOT EXISTS `handshake_info` (`address` TEXT NOT NULL, `vid` TEXT NOT NULL, `endpoint_id` TEXT NOT NULL, `mtu` INTEGER NOT NULL, `max_transaction_size` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            } else {
                cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '30a555531bd98288ff6b4c23f284d261')");
            } else {
                cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '30a555531bd98288ff6b4c23f284d261')");
            }
        }

        public void dropAllTables(r9.c cVar) {
            boolean z = cVar instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `device_state`");
            } else {
                cVar.G0("DROP TABLE IF EXISTS `device_state`");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `handshake_info`");
            } else {
                cVar.G0("DROP TABLE IF EXISTS `handshake_info`");
            }
            if (((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).d(cVar);
                }
            }
        }

        public void onCreate(r9.c cVar) {
            if (((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                }
            }
        }

        public void onOpen(r9.c cVar) {
            ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mDatabase = cVar;
            HawkeyeDeviceStatesDatabase_Impl.this.internalInitInvalidationTracker(cVar);
            if (((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                }
            }
        }

        public void onPostMigrate(r9.c cVar) {
        }

        public void onPreMigrate(r9.c cVar) {
            m9.c.b(cVar);
        }

        public o0.c onValidateSchema(r9.c cVar) {
            HashMap map = new HashMap(5);
            map.put("vid", new t.a("vid", "TEXT", true, 1, (String) null, 1));
            map.put("address", new t.a("address", "TEXT", true, 0, (String) null, 1));
            map.put("device_token_expiration", new t.a("device_token_expiration", "INTEGER", true, 0, (String) null, 1));
            map.put("device_token_needs_refresh", new t.a("device_token_needs_refresh", "INTEGER", true, 0, (String) null, 1));
            map.put("server_token_expiration", new t.a("server_token_expiration", "INTEGER", false, 0, (String) null, 1));
            t tVar = new t("device_state", map, new HashSet(0), new HashSet(0));
            t tVarA = t.a(cVar, "device_state");
            if (!tVar.equals(tVarA)) {
                return new o0.c(false, "device_state(com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
            HashMap map2 = new HashMap(5);
            map2.put("address", new t.a("address", "TEXT", true, 0, (String) null, 1));
            map2.put("vid", new t.a("vid", "TEXT", true, 1, (String) null, 1));
            map2.put("endpoint_id", new t.a("endpoint_id", "TEXT", true, 0, (String) null, 1));
            map2.put("mtu", new t.a("mtu", "INTEGER", true, 0, (String) null, 1));
            map2.put("max_transaction_size", new t.a("max_transaction_size", "INTEGER", true, 0, (String) null, 1));
            t tVar2 = new t("handshake_info", map2, new HashSet(0), new HashSet(0));
            t tVarA2 = t.a(cVar, "handshake_info");
            if (tVar2.equals(tVarA2)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "handshake_info(com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformation).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
        }
    }

    public void clearAllTables() {
        boolean zP;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `device_state`");
            } else {
                writableDatabase.G0("DELETE FROM `device_state`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `handshake_info`");
            } else {
                writableDatabase.G0("DELETE FROM `handshake_info`");
            }
            super.setTransactionSuccessful();
            if (zP) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.P1("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.p()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                } else {
                    writableDatabase.G0("VACUUM");
                }
            }
        }
    }

    protected r createInvalidationTracker() {
        return new r(this, new HashMap(0), new HashMap(0), new String[]{"device_state", "handshake_info"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new a(2), "30a555531bd98288ff6b4c23f284d261", "7c82436f2f42c0e89f756be9cd43cad1")).b());
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase
    public b e() {
        b bVar;
        if (this._hawkeyeDeviceStateDao != null) {
            return this._hawkeyeDeviceStateDao;
        }
        synchronized (this) {
            try {
                if (this._hawkeyeDeviceStateDao == null) {
                    this._hawkeyeDeviceStateDao = new c(this);
                }
                bVar = this._hawkeyeDeviceStateDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase
    public com.disney.wdpro.hawkeye.headless.device_db.handshake.b f() {
        com.disney.wdpro.hawkeye.headless.device_db.handshake.b bVar;
        if (this._hawkeyeDeviceHandshakeInformationDAO != null) {
            return this._hawkeyeDeviceHandshakeInformationDAO;
        }
        synchronized (this) {
            try {
                if (this._hawkeyeDeviceHandshakeInformationDAO == null) {
                    this._hawkeyeDeviceHandshakeInformationDAO = new com.disney.wdpro.hawkeye.headless.device_db.handshake.c(this);
                }
                bVar = this._hawkeyeDeviceHandshakeInformationDAO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public List<i9.b> getAutoMigrations(Map<Class<? extends i9.a>, i9.a> map) {
        return Arrays.asList(new i9.b[0]);
    }

    public Set<Class<? extends i9.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(b.class, c.d());
        map.put(com.disney.wdpro.hawkeye.headless.device_db.handshake.b.class, com.disney.wdpro.hawkeye.headless.device_db.handshake.c.c());
        return map;
    }
}
