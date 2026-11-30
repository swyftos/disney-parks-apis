package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db;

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
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class DisneyUnchartedAdventureLearnMoreDatabase_Impl extends DisneyUnchartedAdventureLearnMoreDatabase {
    private volatile DisneyUnchartedAdventureLearnMoreDao _disneyUnchartedAdventureLearnMoreDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `DisneyUnchartedAdventureLearnMore` (`code` TEXT NOT NULL, `sections` TEXT, `stateAnalytics` TEXT, `dismissAnalytics` TEXT, PRIMARY KEY(`code`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `DisneyUnchartedAdventureLearnMore` (`code` TEXT NOT NULL, `sections` TEXT, `stateAnalytics` TEXT, `dismissAnalytics` TEXT, PRIMARY KEY(`code`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1b9bd9c51877c7ef1560eeda7008d748')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1b9bd9c51877c7ef1560eeda7008d748')");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `DisneyUnchartedAdventureLearnMore`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `DisneyUnchartedAdventureLearnMore`");
                }
                List list = ((RoomDatabase) DisneyUnchartedAdventureLearnMoreDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) DisneyUnchartedAdventureLearnMoreDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) DisneyUnchartedAdventureLearnMoreDatabase_Impl.this).mDatabase = db;
                DisneyUnchartedAdventureLearnMoreDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) DisneyUnchartedAdventureLearnMoreDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(4);
                map.put("code", new TableInfo.Column("code", "TEXT", true, 1, null, 1));
                map.put(OnBoardMetricsAnalyticsConstants.SECTIONS, new TableInfo.Column(OnBoardMetricsAnalyticsConstants.SECTIONS, "TEXT", false, 0, null, 1));
                map.put("stateAnalytics", new TableInfo.Column("stateAnalytics", "TEXT", false, 0, null, 1));
                map.put("dismissAnalytics", new TableInfo.Column("dismissAnalytics", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("DisneyUnchartedAdventureLearnMore", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "DisneyUnchartedAdventureLearnMore");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "DisneyUnchartedAdventureLearnMore(com.go.disney.disneycruise.onboard.model.DisneyUnchartedAdventureLearnMore).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "1b9bd9c51877c7ef1560eeda7008d748", "056dc9a4020e5e9b357df62be8506c59")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "DisneyUnchartedAdventureLearnMore");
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
                writableDatabase.execSQL("DELETE FROM `DisneyUnchartedAdventureLearnMore`");
            } else {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `DisneyUnchartedAdventureLearnMore`");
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
        map.put(DisneyUnchartedAdventureLearnMoreDao.class, DisneyUnchartedAdventureLearnMoreDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase
    public DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao() {
        DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao;
        if (this._disneyUnchartedAdventureLearnMoreDao != null) {
            return this._disneyUnchartedAdventureLearnMoreDao;
        }
        synchronized (this) {
            try {
                if (this._disneyUnchartedAdventureLearnMoreDao == null) {
                    this._disneyUnchartedAdventureLearnMoreDao = new DisneyUnchartedAdventureLearnMoreDao_Impl(this);
                }
                disneyUnchartedAdventureLearnMoreDao = this._disneyUnchartedAdventureLearnMoreDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return disneyUnchartedAdventureLearnMoreDao;
    }
}
