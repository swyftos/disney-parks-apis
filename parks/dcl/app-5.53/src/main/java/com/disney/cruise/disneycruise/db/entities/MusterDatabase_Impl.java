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
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MusterDatabase_Impl;
import com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao_Impl;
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
public final class MusterDatabase_Impl extends MusterDatabase {
    private volatile HomeScreenContentDao _homeScreenContentDao;
    private volatile MusterDrillContentDao _musterDrillContentDao;
    private volatile MusterDrillFlowDao _musterDrillFlowDao;
    private volatile MusterDrillRefreshDataDao _musterDrillRefreshDataDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) { // from class: com.disney.cruise.disneycruise.db.entities.MusterDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MusterDrill` (`id` INTEGER NOT NULL, `station_code` TEXT, PRIMARY KEY(`id`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MusterDrill` (`id` INTEGER NOT NULL, `station_code` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MusterDrillFlow` (`id` INTEGER NOT NULL, `muster_drill_flow` TEXT, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MusterDrillFlow` (`id` INTEGER NOT NULL, `muster_drill_flow` TEXT, PRIMARY KEY(`id`))");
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
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '609dd883f089cf9ea87d77f20a89050c')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '609dd883f089cf9ea87d77f20a89050c')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MusterDrill`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `MusterDrill`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Template`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Template`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `MusterDrillFlow`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MusterDrillFlow`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `RefreshData`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `RefreshData`");
                }
                List list = ((RoomDatabase) MusterDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) MusterDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) MusterDatabase_Impl.this).mDatabase = db;
                MusterDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) MusterDatabase_Impl.this).mCallbacks;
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
                HashMap map = new HashMap(2);
                map.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map.put("station_code", new TableInfo.Column("station_code", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("MusterDrill", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "MusterDrill");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "MusterDrill(com.disney.cruise.disneycruise.db.entities.MusterDrill).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(6);
                map2.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map2.put("code", new TableInfo.Column("code", "TEXT", false, 0, (String) null, 1));
                map2.put("title", new TableInfo.Column("title", "TEXT", false, 0, (String) null, 1));
                map2.put("sections", new TableInfo.Column("sections", "TEXT", false, 0, (String) null, 1));
                map2.put("pages", new TableInfo.Column("pages", "TEXT", false, 0, (String) null, 1));
                map2.put("name", new TableInfo.Column("name", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_Template_name", true, Arrays.asList("name"), Arrays.asList("ASC")));
                TableInfo tableInfo3 = new TableInfo("Template", map2, hashSet, hashSet2);
                TableInfo tableInfo4 = TableInfo.read(db, "Template");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "Template(com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(2);
                map3.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map3.put("muster_drill_flow", new TableInfo.Column("muster_drill_flow", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("MusterDrillFlow", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "MusterDrillFlow");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "MusterDrillFlow(com.disney.cruise.disneycruise.db.entities.MusterDrillFlow).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(3);
                map4.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map4.put("refresh", new TableInfo.Column("refresh", "INTEGER", false, 0, (String) null, 1));
                map4.put("refreshDashboard", new TableInfo.Column("refreshDashboard", "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo("RefreshData", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, "RefreshData");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "RefreshData(com.disney.cruise.disneycruise.db.entities.RefreshData).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "609dd883f089cf9ea87d77f20a89050c", "48779949d1b46cf18292181de89e7935")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"MusterDrill", "Template", "MusterDrillFlow", "RefreshData"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MusterDrill`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MusterDrill`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Template`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Template`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MusterDrillFlow`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MusterDrillFlow`");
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
        map.put(MusterDrillContentDao.class, MusterDrillContentDao_Impl.getRequiredConverters());
        map.put(HomeScreenContentDao.class, HomeScreenContentDao_MusterDatabase_Impl.getRequiredConverters());
        map.put(MusterDrillFlowDao.class, MusterDrillFlowDao_Impl.getRequiredConverters());
        map.put(MusterDrillRefreshDataDao.class, MusterDrillRefreshDataDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.disney.cruise.disneycruise.db.entities.MusterDatabase
    public MusterDrillContentDao musterDrillContentDao() {
        MusterDrillContentDao musterDrillContentDao;
        if (this._musterDrillContentDao != null) {
            return this._musterDrillContentDao;
        }
        synchronized (this) {
            try {
                if (this._musterDrillContentDao == null) {
                    this._musterDrillContentDao = new MusterDrillContentDao_Impl(this);
                }
                musterDrillContentDao = this._musterDrillContentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return musterDrillContentDao;
    }

    @Override // com.disney.cruise.disneycruise.db.entities.MusterDatabase
    public HomeScreenContentDao homeScreenDao() {
        HomeScreenContentDao homeScreenContentDao;
        if (this._homeScreenContentDao != null) {
            return this._homeScreenContentDao;
        }
        synchronized (this) {
            try {
                if (this._homeScreenContentDao == null) {
                    this._homeScreenContentDao = new HomeScreenContentDao_MusterDatabase_Impl(this);
                }
                homeScreenContentDao = this._homeScreenContentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return homeScreenContentDao;
    }

    @Override // com.disney.cruise.disneycruise.db.entities.MusterDatabase
    public MusterDrillFlowDao musterDrillFlowDao() {
        MusterDrillFlowDao musterDrillFlowDao;
        if (this._musterDrillFlowDao != null) {
            return this._musterDrillFlowDao;
        }
        synchronized (this) {
            try {
                if (this._musterDrillFlowDao == null) {
                    this._musterDrillFlowDao = new MusterDrillFlowDao_Impl(this);
                }
                musterDrillFlowDao = this._musterDrillFlowDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return musterDrillFlowDao;
    }

    @Override // com.disney.cruise.disneycruise.db.entities.MusterDatabase
    public MusterDrillRefreshDataDao musterDrillRefreshDataDao() {
        MusterDrillRefreshDataDao musterDrillRefreshDataDao;
        if (this._musterDrillRefreshDataDao != null) {
            return this._musterDrillRefreshDataDao;
        }
        synchronized (this) {
            try {
                if (this._musterDrillRefreshDataDao == null) {
                    this._musterDrillRefreshDataDao = new MusterDrillRefreshDataDao_Impl(this);
                }
                musterDrillRefreshDataDao = this._musterDrillRefreshDataDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return musterDrillRefreshDataDao;
    }
}
