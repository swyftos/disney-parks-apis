package com.disney.wdpro.hawkeye.headless.device_db;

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
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO_Impl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class HawkeyeDeviceStatesDatabase_Impl extends HawkeyeDeviceStatesDatabase {
    private volatile HawkeyeDeviceHandshakeInformationDAO _hawkeyeDeviceHandshakeInformationDAO;
    private volatile HawkeyeDeviceStateDao _hawkeyeDeviceStateDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(2) { // from class: com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                boolean z = supportSQLiteDatabase instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `device_state` (`vid` TEXT NOT NULL, `address` TEXT NOT NULL, `device_token_expiration` INTEGER NOT NULL, `device_token_needs_refresh` INTEGER NOT NULL, `server_token_expiration` INTEGER, PRIMARY KEY(`vid`))");
                } else {
                    supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `device_state` (`vid` TEXT NOT NULL, `address` TEXT NOT NULL, `device_token_expiration` INTEGER NOT NULL, `device_token_needs_refresh` INTEGER NOT NULL, `server_token_expiration` INTEGER, PRIMARY KEY(`vid`))");
                }
                if (!z) {
                    supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `handshake_info` (`address` TEXT NOT NULL, `vid` TEXT NOT NULL, `endpoint_id` TEXT NOT NULL, `mtu` INTEGER NOT NULL, `max_transaction_size` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `handshake_info` (`address` TEXT NOT NULL, `vid` TEXT NOT NULL, `endpoint_id` TEXT NOT NULL, `mtu` INTEGER NOT NULL, `max_transaction_size` INTEGER NOT NULL, PRIMARY KEY(`vid`))");
                }
                if (!z) {
                    supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '30a555531bd98288ff6b4c23f284d261')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '30a555531bd98288ff6b4c23f284d261')");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                boolean z = supportSQLiteDatabase instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "DROP TABLE IF EXISTS `device_state`");
                } else {
                    supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `device_state`");
                }
                if (!z) {
                    supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `handshake_info`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) supportSQLiteDatabase, "DROP TABLE IF EXISTS `handshake_info`");
                }
                if (((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mDatabase = supportSQLiteDatabase;
                HawkeyeDeviceStatesDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) HawkeyeDeviceStatesDatabase_Impl.this).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(5);
                map.put("vid", new TableInfo.Column("vid", "TEXT", true, 1, null, 1));
                map.put(MultipleAddresses.Address.ELEMENT, new TableInfo.Column(MultipleAddresses.Address.ELEMENT, "TEXT", true, 0, null, 1));
                map.put("device_token_expiration", new TableInfo.Column("device_token_expiration", "INTEGER", true, 0, null, 1));
                map.put("device_token_needs_refresh", new TableInfo.Column("device_token_needs_refresh", "INTEGER", true, 0, null, 1));
                map.put("server_token_expiration", new TableInfo.Column("server_token_expiration", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("device_state", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "device_state");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "device_state(com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(5);
                map2.put(MultipleAddresses.Address.ELEMENT, new TableInfo.Column(MultipleAddresses.Address.ELEMENT, "TEXT", true, 0, null, 1));
                map2.put("vid", new TableInfo.Column("vid", "TEXT", true, 1, null, 1));
                map2.put("endpoint_id", new TableInfo.Column("endpoint_id", "TEXT", true, 0, null, 1));
                map2.put("mtu", new TableInfo.Column("mtu", "INTEGER", true, 0, null, 1));
                map2.put("max_transaction_size", new TableInfo.Column("max_transaction_size", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("handshake_info", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "handshake_info");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "handshake_info(com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformation).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "30a555531bd98288ff6b4c23f284d261", "7c82436f2f42c0e89f756be9cd43cad1")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "device_state", "handshake_info");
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
                writableDatabase.execSQL("DELETE FROM `device_state`");
            } else {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `device_state`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `handshake_info`");
            } else {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `handshake_info`");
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
        map.put(HawkeyeDeviceStateDao.class, HawkeyeDeviceStateDao_Impl.getRequiredConverters());
        map.put(HawkeyeDeviceHandshakeInformationDAO.class, HawkeyeDeviceHandshakeInformationDAO_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase
    public HawkeyeDeviceStateDao getDeviceStateDao() {
        HawkeyeDeviceStateDao hawkeyeDeviceStateDao;
        if (this._hawkeyeDeviceStateDao != null) {
            return this._hawkeyeDeviceStateDao;
        }
        synchronized (this) {
            try {
                if (this._hawkeyeDeviceStateDao == null) {
                    this._hawkeyeDeviceStateDao = new HawkeyeDeviceStateDao_Impl(this);
                }
                hawkeyeDeviceStateDao = this._hawkeyeDeviceStateDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hawkeyeDeviceStateDao;
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase
    public HawkeyeDeviceHandshakeInformationDAO getDevieceHandshakeInformationDao() {
        HawkeyeDeviceHandshakeInformationDAO hawkeyeDeviceHandshakeInformationDAO;
        if (this._hawkeyeDeviceHandshakeInformationDAO != null) {
            return this._hawkeyeDeviceHandshakeInformationDAO;
        }
        synchronized (this) {
            try {
                if (this._hawkeyeDeviceHandshakeInformationDAO == null) {
                    this._hawkeyeDeviceHandshakeInformationDAO = new HawkeyeDeviceHandshakeInformationDAO_Impl(this);
                }
                hawkeyeDeviceHandshakeInformationDAO = this._hawkeyeDeviceHandshakeInformationDAO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hawkeyeDeviceHandshakeInformationDAO;
    }
}
