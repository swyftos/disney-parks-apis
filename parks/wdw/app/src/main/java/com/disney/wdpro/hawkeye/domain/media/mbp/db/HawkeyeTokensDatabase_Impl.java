package com.disney.wdpro.hawkeye.domain.media.mbp.db;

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

/* JADX INFO: loaded from: classes33.dex */
@Instrumented
public final class HawkeyeTokensDatabase_Impl extends HawkeyeTokensDatabase {
    private volatile b _hawkeyeMagicBandPlusTokensDao;

    @Instrumented
    class a extends o0.b {
        a(int i) {
            super(i);
        }

        public void createAllTables(r9.c cVar) {
            boolean z = cVar instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `mbp_tokens` (`vid` TEXT NOT NULL, `token_list` TEXT NOT NULL, `expiration_time` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
            } else {
                cVar.F0("CREATE TABLE IF NOT EXISTS `mbp_tokens` (`vid` TEXT NOT NULL, `token_list` TEXT NOT NULL, `expiration_time` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            } else {
                cVar.F0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1f8a2340303c4829e0482eaae45f69b6')");
            } else {
                cVar.F0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1f8a2340303c4829e0482eaae45f69b6')");
            }
        }

        public void dropAllTables(r9.c cVar) {
            if (cVar instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `mbp_tokens`");
            } else {
                cVar.F0("DROP TABLE IF EXISTS `mbp_tokens`");
            }
            if (((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.get(i)).d(cVar);
                }
            }
        }

        public void onCreate(r9.c cVar) {
            if (((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                }
            }
        }

        public void onOpen(r9.c cVar) {
            ((f0) HawkeyeTokensDatabase_Impl.this).mDatabase = cVar;
            HawkeyeTokensDatabase_Impl.this.internalInitInvalidationTracker(cVar);
            if (((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks != null) {
                int size = ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((f0.b) ((f0) HawkeyeTokensDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                }
            }
        }

        public void onPostMigrate(r9.c cVar) {
        }

        public void onPreMigrate(r9.c cVar) {
            m9.c.c(cVar);
        }

        public o0.c onValidateSchema(r9.c cVar) {
            HashMap map = new HashMap(3);
            map.put("vid", new t.a("vid", "TEXT", true, 1, (String) null, 1));
            map.put("token_list", new t.a("token_list", "TEXT", true, 0, (String) null, 1));
            map.put("expiration_time", new t.a("expiration_time", "INTEGER", true, 0, (String) null, 1));
            t tVar = new t("mbp_tokens", map, new HashSet(0), new HashSet(0));
            t tVarA = t.a(cVar, "mbp_tokens");
            if (tVar.equals(tVarA)) {
                return new o0.c(true, (String) null);
            }
            return new o0.c(false, "mbp_tokens(com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeMagicBandPlusTokens).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
        }
    }

    public void clearAllTables() {
        boolean zP;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `mbp_tokens`");
            } else {
                writableDatabase.F0("DELETE FROM `mbp_tokens`");
            }
            super.setTransactionSuccessful();
            if (zP) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.I1("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.p()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                } else {
                    writableDatabase.F0("VACUUM");
                }
            }
        }
    }

    protected r createInvalidationTracker() {
        return new r(this, new HashMap(0), new HashMap(0), new String[]{"mbp_tokens"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new a(1), "1f8a2340303c4829e0482eaae45f69b6", "bb85529a7d8054a5fb3cb2f05401ec4c")).b());
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokensDatabase
    public b e() {
        b bVar;
        if (this._hawkeyeMagicBandPlusTokensDao != null) {
            return this._hawkeyeMagicBandPlusTokensDao;
        }
        synchronized (this) {
            try {
                if (this._hawkeyeMagicBandPlusTokensDao == null) {
                    this._hawkeyeMagicBandPlusTokensDao = new c(this);
                }
                bVar = this._hawkeyeMagicBandPlusTokensDao;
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
        map.put(b.class, c.f());
        return map;
    }
}
