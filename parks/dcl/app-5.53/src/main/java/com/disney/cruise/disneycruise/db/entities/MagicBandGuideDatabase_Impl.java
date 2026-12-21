package com.disney.cruise.disneycruise.db.entities;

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
import com.braze.models.FeatureFlag;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class MagicBandGuideDatabase_Impl extends MagicBandGuideDatabase {
    private volatile HomeScreenContentDao _homeScreenContentDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) { // from class: com.disney.cruise.disneycruise.db.entities.MagicBandGuideDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `RefreshData` (`id` INTEGER NOT NULL, `refresh` INTEGER, `refreshDashboard` INTEGER, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `RefreshData` (`id` INTEGER NOT NULL, `refresh` INTEGER, `refreshDashboard` INTEGER, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ac1e4179aa688107a55d8d27298db0d0')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ac1e4179aa688107a55d8d27298db0d0')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Template`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `Template`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `RefreshData`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `RefreshData`");
                }
                List list = ((RoomDatabase) MagicBandGuideDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) MagicBandGuideDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) MagicBandGuideDatabase_Impl.this).mDatabase = db;
                MagicBandGuideDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) MagicBandGuideDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(6);
                map.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map.put("code", new TableInfo.Column("code", "TEXT", false, 0, (String) null, 1));
                map.put("title", new TableInfo.Column("title", "TEXT", false, 0, (String) null, 1));
                map.put("sections", new TableInfo.Column("sections", "TEXT", false, 0, (String) null, 1));
                map.put("pages", new TableInfo.Column("pages", "TEXT", false, 0, (String) null, 1));
                map.put("name", new TableInfo.Column("name", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_Template_name", true, Arrays.asList("name"), Arrays.asList("ASC")));
                TableInfo tableInfo = new TableInfo("Template", map, hashSet, hashSet2);
                TableInfo tableInfo2 = TableInfo.read(db, "Template");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "Template(com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(3);
                map2.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map2.put("refresh", new TableInfo.Column("refresh", "INTEGER", false, 0, (String) null, 1));
                map2.put("refreshDashboard", new TableInfo.Column("refreshDashboard", "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("RefreshData", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "RefreshData");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "RefreshData(com.disney.cruise.disneycruise.db.entities.RefreshData).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "ac1e4179aa688107a55d8d27298db0d0", "42265b2a5eb5ecaf4da1c9084391b211")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"Template", "RefreshData"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Template`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Template`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `RefreshData`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `RefreshData`");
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
        map.put(HomeScreenContentDao.class, HomeScreenContentDao_MagicBandGuideDatabase_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.disney.cruise.disneycruise.db.entities.MagicBandGuideDatabase
    public HomeScreenContentDao homeScreenDao() {
        HomeScreenContentDao homeScreenContentDao;
        if (this._homeScreenContentDao != null) {
            return this._homeScreenContentDao;
        }
        synchronized (this) {
            try {
                if (this._homeScreenContentDao == null) {
                    this._homeScreenContentDao = new HomeScreenContentDao_MagicBandGuideDatabase_Impl(this);
                }
                homeScreenContentDao = this._homeScreenContentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return homeScreenContentDao;
    }
}
