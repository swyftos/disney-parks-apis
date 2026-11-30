package com.disney.wdpro.support.badging;

import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BadgeCounterDatabase_Impl extends BadgeCounterDatabase {
    private volatile BadgeCounterDao _badgeCounterDao;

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

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "badge_counter");
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "badge_counter");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate(1, "1e458fcc00973fcb622a99a5e597ddb0", "0d15f3a7f9936446522878a5565dcca6") { // from class: com.disney.wdpro.support.badging.BadgeCounterDatabase_Impl.1
            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `badge_counter` (`subscriber` TEXT NOT NULL, `messages` INTEGER NOT NULL, PRIMARY KEY(`subscriber`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1e458fcc00973fcb622a99a5e597ddb0')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `badge_counter`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection sQLiteConnection) {
                BadgeCounterDatabase_Impl.this.internalInitInvalidationTracker(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection sQLiteConnection) {
                DBUtil.dropFtsSyncTriggers(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection sQLiteConnection) {
                HashMap map = new HashMap(2);
                map.put("subscriber", new TableInfo.Column("subscriber", "TEXT", true, 1, null, 1));
                map.put("messages", new TableInfo.Column("messages", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("badge_counter", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "badge_counter");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "badge_counter(com.disney.wdpro.support.badging.BadgeCounterEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    public List<Object> getAutoMigrations(Map<Class<Object>, Object> map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(BadgeCounterDao.class, BadgeCounterDao_Impl.getRequiredConverters());
        return map;
    }
}
