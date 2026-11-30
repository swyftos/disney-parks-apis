package com.venuenext.vncoredata.data.storage.database;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f;
import androidx.room.f0;
import androidx.room.o0;
import androidx.room.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.HashMap;
import java.util.HashSet;
import m9.t;
import r9.c;
import r9.d;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class AppStorageDatabase_Impl extends AppStorageDatabase {
    private volatile KeyValueDao _keyValueDao;

    public void clearAllTables() {
        boolean zP;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `KeyValue`");
            } else {
                writableDatabase.G0("DELETE FROM `KeyValue`");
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
        return new r(this, new String[]{"KeyValue"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new o0.b(1) { // from class: com.venuenext.vncoredata.data.storage.database.AppStorageDatabase_Impl.1
            public void createAllTables(c cVar) {
                boolean z = cVar instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `KeyValue` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, `encrypted` INTEGER NOT NULL, `encryption_data` TEXT, PRIMARY KEY(`key`))");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS `KeyValue` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, `encrypted` INTEGER NOT NULL, `encryption_data` TEXT, PRIMARY KEY(`key`))");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"9db3d22061caccb9ac392151fa01cb32\")");
                } else {
                    cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"9db3d22061caccb9ac392151fa01cb32\")");
                }
            }

            public void dropAllTables(c cVar) {
                if (cVar instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `KeyValue`");
                } else {
                    cVar.G0("DROP TABLE IF EXISTS `KeyValue`");
                }
            }

            protected void onCreate(c cVar) {
                if (((f0) AppStorageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) AppStorageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) AppStorageDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                    }
                }
            }

            public void onOpen(c cVar) {
                ((f0) AppStorageDatabase_Impl.this).mDatabase = cVar;
                AppStorageDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (((f0) AppStorageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) AppStorageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) AppStorageDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                    }
                }
            }

            protected void validateMigration(c cVar) {
                HashMap map = new HashMap(4);
                map.put("key", new t.a("key", "TEXT", true, 1));
                map.put("value", new t.a("value", "TEXT", true, 0));
                map.put("encrypted", new t.a("encrypted", "INTEGER", true, 0));
                map.put("encryption_data", new t.a("encryption_data", "TEXT", false, 0));
                t tVar = new t("KeyValue", map, new HashSet(0), new HashSet(0));
                t tVarA = t.a(cVar, "KeyValue");
                if (tVar.equals(tVarA)) {
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle KeyValue(com.venuenext.vncoredata.data.storage.database.KeyValue).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
        }, "9db3d22061caccb9ac392151fa01cb32", "022452c62f38a4a306900d1559cb46a4")).b());
    }

    @Override // com.venuenext.vncoredata.data.storage.database.AppStorageDatabase
    public KeyValueDao keyValueDao() {
        KeyValueDao keyValueDao;
        if (this._keyValueDao != null) {
            return this._keyValueDao;
        }
        synchronized (this) {
            try {
                if (this._keyValueDao == null) {
                    this._keyValueDao = new KeyValueDao_Impl(this);
                }
                keyValueDao = this._keyValueDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return keyValueDao;
    }
}
