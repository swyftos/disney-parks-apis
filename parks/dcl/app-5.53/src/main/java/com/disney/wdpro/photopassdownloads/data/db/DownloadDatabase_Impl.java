package com.disney.wdpro.photopassdownloads.data.db;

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
public final class DownloadDatabase_Impl extends DownloadDatabase {
    private volatile DownloadDao _downloadDao;

    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(1) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase_Impl.1
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            public void createAllTables(SupportSQLiteDatabase _db) {
                boolean z = _db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `downloads` (`mediaId` TEXT NOT NULL, `mediaName` TEXT NOT NULL, `url` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `state` TEXT, `progress` INTEGER NOT NULL, PRIMARY KEY(`mediaId`))");
                } else {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS `downloads` (`mediaId` TEXT NOT NULL, `mediaName` TEXT NOT NULL, `url` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `state` TEXT, `progress` INTEGER NOT NULL, PRIMARY KEY(`mediaId`))");
                }
                if (!z) {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS `download_session` (`id` INTEGER NOT NULL, `state` TEXT, `notificationDisplayed` INTEGER NOT NULL, `retried` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `download_session` (`id` INTEGER NOT NULL, `state` TEXT, `notificationDisplayed` INTEGER NOT NULL, `retried` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35753686975f395190b600eafe1a8d3d')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35753686975f395190b600eafe1a8d3d')");
                }
            }

            public void dropAllTables(SupportSQLiteDatabase _db) {
                boolean z = _db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `downloads`");
                } else {
                    _db.execSQL("DROP TABLE IF EXISTS `downloads`");
                }
                if (!z) {
                    _db.execSQL("DROP TABLE IF EXISTS `download_session`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `download_session`");
                }
                if (((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            public void onCreate(SupportSQLiteDatabase _db) {
                if (((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            public void onOpen(SupportSQLiteDatabase _db) {
                ((RoomDatabase) DownloadDatabase_Impl.this).mDatabase = _db;
                DownloadDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) DownloadDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(7);
                map.put("mediaId", new TableInfo.Column("mediaId", "TEXT", true, 1, (String) null, 1));
                map.put("mediaName", new TableInfo.Column("mediaName", "TEXT", true, 0, (String) null, 1));
                map.put("url", new TableInfo.Column("url", "TEXT", true, 0, (String) null, 1));
                map.put("mimeType", new TableInfo.Column("mimeType", "TEXT", true, 0, (String) null, 1));
                map.put("fileSize", new TableInfo.Column("fileSize", "INTEGER", true, 0, (String) null, 1));
                map.put("state", new TableInfo.Column("state", "TEXT", false, 0, (String) null, 1));
                map.put("progress", new TableInfo.Column("progress", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("downloads", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, "downloads");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "downloads(com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(4);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String) null, 1));
                map2.put("state", new TableInfo.Column("state", "TEXT", false, 0, (String) null, 1));
                map2.put("notificationDisplayed", new TableInfo.Column("notificationDisplayed", "INTEGER", true, 0, (String) null, 1));
                map2.put("retried", new TableInfo.Column("retried", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("download_session", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(_db, "download_session");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "download_session(com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "35753686975f395190b600eafe1a8d3d", "8bfd0e84152b6ab778e36f0916ead279")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"downloads", "download_session"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `downloads`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `downloads`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `download_session`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `download_session`");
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
        map.put(DownloadDao.class, DownloadDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase
    public DownloadDao downloadDao() {
        DownloadDao downloadDao;
        if (this._downloadDao != null) {
            return this._downloadDao;
        }
        synchronized (this) {
            try {
                if (this._downloadDao == null) {
                    this._downloadDao = new DownloadDao_Impl(this);
                }
                downloadDao = this._downloadDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return downloadDao;
    }
}
