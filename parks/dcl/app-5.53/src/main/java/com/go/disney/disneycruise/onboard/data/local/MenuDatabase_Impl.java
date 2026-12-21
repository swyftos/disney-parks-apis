package com.go.disney.disneycruise.onboard.data.local;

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
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao_Impl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class MenuDatabase_Impl extends MenuDatabase {
    private volatile MenuLearnMoreDao _menuLearnMoreDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) { // from class: com.go.disney.disneycruise.onboard.data.local.MenuDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `LearnMore` (`id` INTEGER NOT NULL, `dockedFooter_action` TEXT, `dockedFooter_code` TEXT, `dockedFooter_label` TEXT, `dockedFooter_type` TEXT, `pageContent_code` TEXT, `pageContent_sections` TEXT, PRIMARY KEY(`id`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `LearnMore` (`id` INTEGER NOT NULL, `dockedFooter_action` TEXT, `dockedFooter_code` TEXT, `dockedFooter_label` TEXT, `dockedFooter_type` TEXT, `pageContent_code` TEXT, `pageContent_sections` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5e21b8f76efe997410b5573f6a03354d')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5e21b8f76efe997410b5573f6a03354d')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `LearnMore`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `LearnMore`");
                }
                List list = ((RoomDatabase) MenuDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) MenuDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) MenuDatabase_Impl.this).mDatabase = db;
                MenuDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) MenuDatabase_Impl.this).mCallbacks;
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
                HashMap map = new HashMap(7);
                map.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map.put("dockedFooter_action", new TableInfo.Column("dockedFooter_action", "TEXT", false, 0, (String) null, 1));
                map.put("dockedFooter_code", new TableInfo.Column("dockedFooter_code", "TEXT", false, 0, (String) null, 1));
                map.put("dockedFooter_label", new TableInfo.Column("dockedFooter_label", "TEXT", false, 0, (String) null, 1));
                map.put("dockedFooter_type", new TableInfo.Column("dockedFooter_type", "TEXT", false, 0, (String) null, 1));
                map.put("pageContent_code", new TableInfo.Column("pageContent_code", "TEXT", false, 0, (String) null, 1));
                map.put("pageContent_sections", new TableInfo.Column("pageContent_sections", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("LearnMore", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "LearnMore");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "LearnMore(com.go.disney.disneycruise.onboard.model.LearnMore).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "5e21b8f76efe997410b5573f6a03354d", "577327d905549fdd621c8e87bf4eb5c6")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"LearnMore"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `LearnMore`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `LearnMore`");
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
        map.put(MenuLearnMoreDao.class, MenuLearnMoreDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.onboard.data.local.MenuDatabase
    public MenuLearnMoreDao menuLearnMoreDao() {
        MenuLearnMoreDao menuLearnMoreDao;
        if (this._menuLearnMoreDao != null) {
            return this._menuLearnMoreDao;
        }
        synchronized (this) {
            try {
                if (this._menuLearnMoreDao == null) {
                    this._menuLearnMoreDao = new MenuLearnMoreDao_Impl(this);
                }
                menuLearnMoreDao = this._menuLearnMoreDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuLearnMoreDao;
    }
}
