package com.disney.wdpro.mblecore.data.storage;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f;
import androidx.room.f0;
import androidx.room.o0;
import androidx.room.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import i9.a;
import i9.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m9.t;
import r9.c;
import r9.d;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Instrumented
public final class TokenDatabase_Impl extends TokenDatabase {
    private volatile TokenDao _tokenDao;

    public void clearAllTables() {
        boolean zP;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MbleTokenEntity`");
            } else {
                writableDatabase.G0("DELETE FROM `MbleTokenEntity`");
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
        return new r(this, new HashMap(0), new HashMap(0), new String[]{"MbleTokenEntity"});
    }

    protected d createOpenHelper(f fVar) {
        return fVar.c.a(d.b.a(fVar.a).d(fVar.b).c(new o0(fVar, new o0.b(2) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDatabase_Impl.1
            public void createAllTables(c cVar) {
                boolean z = cVar instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS `MbleTokenEntity` (`token_id` TEXT NOT NULL, `is_used` INTEGER NOT NULL, `expirationTTL` INTEGER NOT NULL, `dropTTL` INTEGER NOT NULL, PRIMARY KEY(`token_id`))");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS `MbleTokenEntity` (`token_id` TEXT NOT NULL, `is_used` INTEGER NOT NULL, `expirationTTL` INTEGER NOT NULL, `dropTTL` INTEGER NOT NULL, PRIMARY KEY(`token_id`))");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    cVar.G0("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c82a4dec98caa2740b394ff4a255ed36')");
                } else {
                    cVar.G0("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c82a4dec98caa2740b394ff4a255ed36')");
                }
            }

            public void dropAllTables(c cVar) {
                if (cVar instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) cVar, "DROP TABLE IF EXISTS `MbleTokenEntity`");
                } else {
                    cVar.G0("DROP TABLE IF EXISTS `MbleTokenEntity`");
                }
                if (((f0) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) TokenDatabase_Impl.this).mCallbacks.get(i)).d(cVar);
                    }
                }
            }

            public void onCreate(c cVar) {
                if (((f0) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) TokenDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                    }
                }
            }

            public void onOpen(c cVar) {
                ((f0) TokenDatabase_Impl.this).mDatabase = cVar;
                TokenDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (((f0) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((f0) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((f0.b) ((f0) TokenDatabase_Impl.this).mCallbacks.get(i)).f(cVar);
                    }
                }
            }

            public void onPostMigrate(c cVar) {
            }

            public void onPreMigrate(c cVar) {
                m9.c.b(cVar);
            }

            public o0.c onValidateSchema(c cVar) {
                HashMap map = new HashMap(4);
                map.put("token_id", new t.a("token_id", "TEXT", true, 1, (String) null, 1));
                map.put("is_used", new t.a("is_used", "INTEGER", true, 0, (String) null, 1));
                map.put("expirationTTL", new t.a("expirationTTL", "INTEGER", true, 0, (String) null, 1));
                map.put("dropTTL", new t.a("dropTTL", "INTEGER", true, 0, (String) null, 1));
                t tVar = new t("MbleTokenEntity", map, new HashSet(0), new HashSet(0));
                t tVarA = t.a(cVar, "MbleTokenEntity");
                if (tVar.equals(tVarA)) {
                    return new o0.c(true, (String) null);
                }
                return new o0.c(false, "MbleTokenEntity(com.disney.wdpro.mblecore.data.storage.MbleTokenEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
        }, "c82a4dec98caa2740b394ff4a255ed36", "f1ef6cde31d30d848bc855a4903800c4")).b());
    }

    public List<b> getAutoMigrations(Map<Class<? extends a>, a> map) {
        return Arrays.asList(new b[0]);
    }

    public Set<Class<? extends a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(TokenDao.class, TokenDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDatabase
    public TokenDao tokenDao() {
        TokenDao tokenDao;
        if (this._tokenDao != null) {
            return this._tokenDao;
        }
        synchronized (this) {
            try {
                if (this._tokenDao == null) {
                    this._tokenDao = new TokenDao_Impl(this);
                }
                tokenDao = this._tokenDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tokenDao;
    }
}
