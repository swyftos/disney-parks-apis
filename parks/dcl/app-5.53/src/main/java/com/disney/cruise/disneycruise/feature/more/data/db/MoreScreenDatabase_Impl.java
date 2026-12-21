package com.disney.cruise.disneycruise.feature.more.data.db;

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
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class MoreScreenDatabase_Impl extends MoreScreenDatabase {
    private volatile MoreScreenDao _moreScreenDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MoreScreenContent` (`id` INTEGER NOT NULL, `moreScreen` TEXT, PRIMARY KEY(`id`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MoreScreenContent` (`id` INTEGER NOT NULL, `moreScreen` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8a8c7f75625eda08e9b5338ce2ac3441')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8a8c7f75625eda08e9b5338ce2ac3441')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MoreScreenContent`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `MoreScreenContent`");
                }
                List list = ((RoomDatabase) MoreScreenDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) MoreScreenDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) MoreScreenDatabase_Impl.this).mDatabase = db;
                MoreScreenDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) MoreScreenDatabase_Impl.this).mCallbacks;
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
                map.put("moreScreen", new TableInfo.Column("moreScreen", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("MoreScreenContent", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "MoreScreenContent");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "MoreScreenContent(com.go.disney.disneycruise.onboard.model.more.MoreScreenContent).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "8a8c7f75625eda08e9b5338ce2ac3441", "dda818f3234542f664ff96fd51af8348")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"MoreScreenContent"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MoreScreenContent`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MoreScreenContent`");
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
        map.put(MoreScreenDao.class, MoreScreenDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase
    public MoreScreenDao moreScreenDao() {
        MoreScreenDao moreScreenDao;
        if (this._moreScreenDao != null) {
            return this._moreScreenDao;
        }
        synchronized (this) {
            try {
                if (this._moreScreenDao == null) {
                    this._moreScreenDao = new MoreScreenDao_Impl(this);
                }
                moreScreenDao = this._moreScreenDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return moreScreenDao;
    }
}
