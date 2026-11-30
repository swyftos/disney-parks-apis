package com.disney.wdpro.support.badging;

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
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class BadgeCounterDatabase_Impl extends BadgeCounterDatabase {
    private volatile BadgeCounterDao _badgeCounterDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(2) { // from class: com.disney.wdpro.support.badging.BadgeCounterDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase _db) {
                boolean z = _db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `badge_counter` (`subscriber` TEXT NOT NULL, `messages` INTEGER NOT NULL, `badgeMessageString` TEXT, PRIMARY KEY(`subscriber`))");
                } else {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS `badge_counter` (`subscriber` TEXT NOT NULL, `messages` INTEGER NOT NULL, `badgeMessageString` TEXT, PRIMARY KEY(`subscriber`))");
                }
                if (!z) {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ba223566121929d9cde927583c0a8d8b')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ba223566121929d9cde927583c0a8d8b')");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase _db) {
                if (_db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `badge_counter`");
                } else {
                    _db.execSQL("DROP TABLE IF EXISTS `badge_counter`");
                }
                if (((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase _db) {
                if (((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase _db) {
                ((RoomDatabase) BadgeCounterDatabase_Impl.this).mDatabase = _db;
                BadgeCounterDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) BadgeCounterDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(3);
                map.put("subscriber", new TableInfo.Column("subscriber", "TEXT", true, 1, null, 1));
                map.put(MMEConstants.INAUTHENTICATE_MESSAGES, new TableInfo.Column(MMEConstants.INAUTHENTICATE_MESSAGES, "INTEGER", true, 0, null, 1));
                map.put("badgeMessageString", new TableInfo.Column("badgeMessageString", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("badge_counter", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, "badge_counter");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "badge_counter(com.disney.wdpro.support.badging.BadgeCounterEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "ba223566121929d9cde927583c0a8d8b", "37e4907c14cbceddee2e226e0ef464ee")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "badge_counter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `badge_counter`");
            } else {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `badge_counter`");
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
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "VACUUM");
                }
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(BadgeCounterDao.class, BadgeCounterDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDatabase
    public BadgeCounterDao badgeCounterDao() {
        BadgeCounterDao badgeCounterDao;
        if (this._badgeCounterDao != null) {
            return this._badgeCounterDao;
        }
        synchronized (this) {
            try {
                if (this._badgeCounterDao == null) {
                    this._badgeCounterDao = new BadgeCounterDao_Impl(this);
                }
                badgeCounterDao = this._badgeCounterDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return badgeCounterDao;
    }
}
