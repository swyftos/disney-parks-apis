package com.disney.wdpro.mblecore.data.storage;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Instrumented
public final class TokenDatabase_Impl extends TokenDatabase {
    private volatile TokenDao _tokenDao;

    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(2) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDatabase_Impl.1
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            public void createAllTables(SupportSQLiteDatabase _db) {
                boolean z = _db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `MbleTokenEntity` (`token_id` TEXT NOT NULL, `is_used` INTEGER NOT NULL, `expirationTTL` INTEGER NOT NULL, `dropTTL` INTEGER NOT NULL, PRIMARY KEY(`token_id`))");
                } else {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS `MbleTokenEntity` (`token_id` TEXT NOT NULL, `is_used` INTEGER NOT NULL, `expirationTTL` INTEGER NOT NULL, `dropTTL` INTEGER NOT NULL, PRIMARY KEY(`token_id`))");
                }
                if (!z) {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c82a4dec98caa2740b394ff4a255ed36')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c82a4dec98caa2740b394ff4a255ed36')");
                }
            }

            public void dropAllTables(SupportSQLiteDatabase _db) {
                if (_db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `MbleTokenEntity`");
                } else {
                    _db.execSQL("DROP TABLE IF EXISTS `MbleTokenEntity`");
                }
                if (((RoomDatabase) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            public void onCreate(SupportSQLiteDatabase _db) {
                if (((RoomDatabase) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            public void onOpen(SupportSQLiteDatabase _db) {
                ((RoomDatabase) TokenDatabase_Impl.this).mDatabase = _db;
                TokenDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((RoomDatabase) TokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) TokenDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(4);
                map.put("token_id", new TableInfo.Column("token_id", "TEXT", true, 1, (String) null, 1));
                map.put("is_used", new TableInfo.Column("is_used", "INTEGER", true, 0, (String) null, 1));
                map.put("expirationTTL", new TableInfo.Column("expirationTTL", "INTEGER", true, 0, (String) null, 1));
                map.put("dropTTL", new TableInfo.Column("dropTTL", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("MbleTokenEntity", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, "MbleTokenEntity");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "MbleTokenEntity(com.disney.wdpro.mblecore.data.storage.MbleTokenEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "c82a4dec98caa2740b394ff4a255ed36", "f1ef6cde31d30d848bc855a4903800c4")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"MbleTokenEntity"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MbleTokenEntity`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MbleTokenEntity`");
            }
            super.setTransactionSuccessful();
            if (zInTransaction) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (!(writableDatabase instanceof SQLiteDatabase)) {
                    writableDatabase.execSQL("VACUUM");
                } else {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                }
            }
        }
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(TokenDao.class, TokenDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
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
