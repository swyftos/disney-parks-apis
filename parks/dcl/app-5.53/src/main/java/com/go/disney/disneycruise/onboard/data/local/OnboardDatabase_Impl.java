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
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao_Impl;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class OnboardDatabase_Impl extends OnboardDatabase {
    private volatile VirtualQueueDao _virtualQueueDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) { // from class: com.go.disney.disneycruise.onboard.data.local.OnboardDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VirtualQueue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `queueName` TEXT, `refreshInterval` INTEGER, `state` TEXT, `maxPartySize` INTEGER, `isRequireRefresh` INTEGER NOT NULL, `sortOrder` INTEGER NOT NULL, `state_startTime` TEXT, `state_startTimeLabel` TEXT, `state_endTime` TEXT, `state_endTimeLabel` TEXT, `state_title` TEXT, `state_location` TEXT, `state_description1` TEXT, `state_description2` TEXT, `state_gradientId` TEXT, `state_ashoreTime` TEXT, `state_aboardTime` TEXT, `state_joinStartTime` TEXT, `position_positionType` TEXT, `position_positionNumber` INTEGER, `position_estimatedTimeRange` TEXT, `info_title` TEXT, `info_subtitle` TEXT, `info_descriptions` TEXT, `info_hero_mediaType` TEXT, `info_hero_mediaPath` TEXT, `info_hero_accessibilityDescription` TEXT, `info_footer_title` TEXT, `info_footer_descriptions` TEXT, `alert_content_title` TEXT, `alert_content_subtitle` TEXT, `alert_accessibility_title` TEXT, `alert_accessibility_subtitle` TEXT, `alert_button_ctaNoButton_label` TEXT, `alert_button_ctaNoButton_alt` TEXT, `alert_button_ctaYesButton_label` TEXT, `alert_button_ctaYesButton_action` TEXT, `ticket_title` TEXT, `ticket_subtitle` TEXT, `ticket_description1` TEXT, `ticket_description2` TEXT, `ticket_hero_mediaType` TEXT, `ticket_hero_mediaPath` TEXT, `ticket_hero_accessibilityDescription` TEXT, `ticket_footer_title` TEXT, `ticket_footer_descriptions` TEXT)");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VirtualQueue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `queueName` TEXT, `refreshInterval` INTEGER, `state` TEXT, `maxPartySize` INTEGER, `isRequireRefresh` INTEGER NOT NULL, `sortOrder` INTEGER NOT NULL, `state_startTime` TEXT, `state_startTimeLabel` TEXT, `state_endTime` TEXT, `state_endTimeLabel` TEXT, `state_title` TEXT, `state_location` TEXT, `state_description1` TEXT, `state_description2` TEXT, `state_gradientId` TEXT, `state_ashoreTime` TEXT, `state_aboardTime` TEXT, `state_joinStartTime` TEXT, `position_positionType` TEXT, `position_positionNumber` INTEGER, `position_estimatedTimeRange` TEXT, `info_title` TEXT, `info_subtitle` TEXT, `info_descriptions` TEXT, `info_hero_mediaType` TEXT, `info_hero_mediaPath` TEXT, `info_hero_accessibilityDescription` TEXT, `info_footer_title` TEXT, `info_footer_descriptions` TEXT, `alert_content_title` TEXT, `alert_content_subtitle` TEXT, `alert_accessibility_title` TEXT, `alert_accessibility_subtitle` TEXT, `alert_button_ctaNoButton_label` TEXT, `alert_button_ctaNoButton_alt` TEXT, `alert_button_ctaYesButton_label` TEXT, `alert_button_ctaYesButton_action` TEXT, `ticket_title` TEXT, `ticket_subtitle` TEXT, `ticket_description1` TEXT, `ticket_description2` TEXT, `ticket_hero_mediaType` TEXT, `ticket_hero_mediaPath` TEXT, `ticket_hero_accessibilityDescription` TEXT, `ticket_footer_title` TEXT, `ticket_footer_descriptions` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_VirtualQueue_queueName` ON `VirtualQueue` (`queueName`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_VirtualQueue_queueName` ON `VirtualQueue` (`queueName`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0927edd9e7e78790166c6821679e4db4')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0927edd9e7e78790166c6821679e4db4')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VirtualQueue`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `VirtualQueue`");
                }
                List list = ((RoomDatabase) OnboardDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) OnboardDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) OnboardDatabase_Impl.this).mDatabase = db;
                OnboardDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) OnboardDatabase_Impl.this).mCallbacks;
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
                HashMap map = new HashMap(47);
                map.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map.put("queueName", new TableInfo.Column("queueName", "TEXT", false, 0, (String) null, 1));
                map.put("refreshInterval", new TableInfo.Column("refreshInterval", "INTEGER", false, 0, (String) null, 1));
                map.put("state", new TableInfo.Column("state", "TEXT", false, 0, (String) null, 1));
                map.put("maxPartySize", new TableInfo.Column("maxPartySize", "INTEGER", false, 0, (String) null, 1));
                map.put("isRequireRefresh", new TableInfo.Column("isRequireRefresh", "INTEGER", true, 0, (String) null, 1));
                map.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, (String) null, 1));
                map.put("state_startTime", new TableInfo.Column("state_startTime", "TEXT", false, 0, (String) null, 1));
                map.put("state_startTimeLabel", new TableInfo.Column("state_startTimeLabel", "TEXT", false, 0, (String) null, 1));
                map.put("state_endTime", new TableInfo.Column("state_endTime", "TEXT", false, 0, (String) null, 1));
                map.put("state_endTimeLabel", new TableInfo.Column("state_endTimeLabel", "TEXT", false, 0, (String) null, 1));
                map.put("state_title", new TableInfo.Column("state_title", "TEXT", false, 0, (String) null, 1));
                map.put("state_location", new TableInfo.Column("state_location", "TEXT", false, 0, (String) null, 1));
                map.put("state_description1", new TableInfo.Column("state_description1", "TEXT", false, 0, (String) null, 1));
                map.put("state_description2", new TableInfo.Column("state_description2", "TEXT", false, 0, (String) null, 1));
                map.put("state_gradientId", new TableInfo.Column("state_gradientId", "TEXT", false, 0, (String) null, 1));
                map.put("state_ashoreTime", new TableInfo.Column("state_ashoreTime", "TEXT", false, 0, (String) null, 1));
                map.put("state_aboardTime", new TableInfo.Column("state_aboardTime", "TEXT", false, 0, (String) null, 1));
                map.put("state_joinStartTime", new TableInfo.Column("state_joinStartTime", "TEXT", false, 0, (String) null, 1));
                map.put("position_positionType", new TableInfo.Column("position_positionType", "TEXT", false, 0, (String) null, 1));
                map.put("position_positionNumber", new TableInfo.Column("position_positionNumber", "INTEGER", false, 0, (String) null, 1));
                map.put("position_estimatedTimeRange", new TableInfo.Column("position_estimatedTimeRange", "TEXT", false, 0, (String) null, 1));
                map.put("info_title", new TableInfo.Column("info_title", "TEXT", false, 0, (String) null, 1));
                map.put("info_subtitle", new TableInfo.Column("info_subtitle", "TEXT", false, 0, (String) null, 1));
                map.put("info_descriptions", new TableInfo.Column("info_descriptions", "TEXT", false, 0, (String) null, 1));
                map.put("info_hero_mediaType", new TableInfo.Column("info_hero_mediaType", "TEXT", false, 0, (String) null, 1));
                map.put("info_hero_mediaPath", new TableInfo.Column("info_hero_mediaPath", "TEXT", false, 0, (String) null, 1));
                map.put("info_hero_accessibilityDescription", new TableInfo.Column("info_hero_accessibilityDescription", "TEXT", false, 0, (String) null, 1));
                map.put("info_footer_title", new TableInfo.Column("info_footer_title", "TEXT", false, 0, (String) null, 1));
                map.put("info_footer_descriptions", new TableInfo.Column("info_footer_descriptions", "TEXT", false, 0, (String) null, 1));
                map.put("alert_content_title", new TableInfo.Column("alert_content_title", "TEXT", false, 0, (String) null, 1));
                map.put("alert_content_subtitle", new TableInfo.Column("alert_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map.put("alert_accessibility_title", new TableInfo.Column("alert_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map.put("alert_accessibility_subtitle", new TableInfo.Column("alert_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map.put("alert_button_ctaNoButton_label", new TableInfo.Column("alert_button_ctaNoButton_label", "TEXT", false, 0, (String) null, 1));
                map.put("alert_button_ctaNoButton_alt", new TableInfo.Column("alert_button_ctaNoButton_alt", "TEXT", false, 0, (String) null, 1));
                map.put("alert_button_ctaYesButton_label", new TableInfo.Column("alert_button_ctaYesButton_label", "TEXT", false, 0, (String) null, 1));
                map.put("alert_button_ctaYesButton_action", new TableInfo.Column("alert_button_ctaYesButton_action", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_title", new TableInfo.Column("ticket_title", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_subtitle", new TableInfo.Column("ticket_subtitle", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_description1", new TableInfo.Column("ticket_description1", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_description2", new TableInfo.Column("ticket_description2", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_hero_mediaType", new TableInfo.Column("ticket_hero_mediaType", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_hero_mediaPath", new TableInfo.Column("ticket_hero_mediaPath", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_hero_accessibilityDescription", new TableInfo.Column("ticket_hero_accessibilityDescription", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_footer_title", new TableInfo.Column("ticket_footer_title", "TEXT", false, 0, (String) null, 1));
                map.put("ticket_footer_descriptions", new TableInfo.Column("ticket_footer_descriptions", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_VirtualQueue_queueName", true, Arrays.asList("queueName"), Arrays.asList("ASC")));
                TableInfo tableInfo = new TableInfo("VirtualQueue", map, hashSet, hashSet2);
                TableInfo tableInfo2 = TableInfo.read(db, "VirtualQueue");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "VirtualQueue(com.go.disney.disneycruise.onboard.model.VirtualQueue).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "0927edd9e7e78790166c6821679e4db4", "bcb2ce71bf3183383485a6c088a253c1")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"VirtualQueue"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VirtualQueue`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VirtualQueue`");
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
        map.put(VirtualQueueDao.class, VirtualQueueDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.onboard.data.local.OnboardDatabase
    public VirtualQueueDao virtualQueueDao() {
        VirtualQueueDao virtualQueueDao;
        if (this._virtualQueueDao != null) {
            return this._virtualQueueDao;
        }
        synchronized (this) {
            try {
                if (this._virtualQueueDao == null) {
                    this._virtualQueueDao = new VirtualQueueDao_Impl(this);
                }
                virtualQueueDao = this._virtualQueueDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return virtualQueueDao;
    }
}
