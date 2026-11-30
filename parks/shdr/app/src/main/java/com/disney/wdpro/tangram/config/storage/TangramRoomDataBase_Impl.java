package com.disney.wdpro.tangram.config.storage;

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
public final class TangramRoomDataBase_Impl extends TangramRoomDataBase {
    private volatile DataSourceDao _dataSourceDao;
    private volatile LoadedVersionDao _loadedVersionDao;
    private volatile PageDao _pageDao;
    private volatile StyleDao _styleDao;
    private volatile TabDao _tabDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "table_das", "table_page", "table_tab", "table_loaded_version", "table_style");
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramRoomDataBase
    public DataSourceDao createDataSourceDao() {
        DataSourceDao dataSourceDao;
        if (this._dataSourceDao != null) {
            return this._dataSourceDao;
        }
        synchronized (this) {
            try {
                if (this._dataSourceDao == null) {
                    this._dataSourceDao = new DataSourceDao_Impl(this);
                }
                dataSourceDao = this._dataSourceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dataSourceDao;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "table_das", "table_page", "table_tab", "table_loaded_version", "table_style");
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramRoomDataBase
    public LoadedVersionDao createLoadedVersionDao() {
        LoadedVersionDao loadedVersionDao;
        if (this._loadedVersionDao != null) {
            return this._loadedVersionDao;
        }
        synchronized (this) {
            try {
                if (this._loadedVersionDao == null) {
                    this._loadedVersionDao = new LoadedVersionDao_Impl(this);
                }
                loadedVersionDao = this._loadedVersionDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return loadedVersionDao;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate(3, "de1c370bb5f047a1edd73aa1f95bc365", "36d52da4a0ed018c949356de697d300c") { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase_Impl.1
            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `table_das` (`code` TEXT NOT NULL, `data_source` TEXT, PRIMARY KEY(`code`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `table_page` (`id` TEXT NOT NULL, `page_bean` TEXT, PRIMARY KEY(`id`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `table_tab` (`id` TEXT NOT NULL, `tab_bean` TEXT, PRIMARY KEY(`id`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `table_loaded_version` (`rawKey` TEXT NOT NULL, `code` INTEGER NOT NULL, `md5` TEXT NOT NULL, PRIMARY KEY(`rawKey`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `table_style` (`id` TEXT NOT NULL, `style` TEXT, PRIMARY KEY(`id`))");
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'de1c370bb5f047a1edd73aa1f95bc365')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `table_das`");
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `table_page`");
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `table_tab`");
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `table_loaded_version`");
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `table_style`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection sQLiteConnection) {
                TangramRoomDataBase_Impl.this.internalInitInvalidationTracker(sQLiteConnection);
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
                map.put("code", new TableInfo.Column("code", "TEXT", true, 1, null, 1));
                map.put("data_source", new TableInfo.Column("data_source", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("table_das", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "table_das");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "table_das(com.disney.wdpro.tangram.config.storage.DataSourceEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(2);
                map2.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map2.put("page_bean", new TableInfo.Column("page_bean", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("table_page", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, "table_page");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenDelegate.ValidationResult(false, "table_page(com.disney.wdpro.tangram.config.storage.PageEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(2);
                map3.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map3.put("tab_bean", new TableInfo.Column("tab_bean", "TEXT", false, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("table_tab", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(sQLiteConnection, "table_tab");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenDelegate.ValidationResult(false, "table_tab(com.disney.wdpro.tangram.config.storage.TabEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(3);
                map4.put("rawKey", new TableInfo.Column("rawKey", "TEXT", true, 1, null, 1));
                map4.put("code", new TableInfo.Column("code", "INTEGER", true, 0, null, 1));
                map4.put("md5", new TableInfo.Column("md5", "TEXT", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("table_loaded_version", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(sQLiteConnection, "table_loaded_version");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenDelegate.ValidationResult(false, "table_loaded_version(com.disney.wdpro.tangram.config.storage.LoadedVersionEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(2);
                map5.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map5.put("style", new TableInfo.Column("style", "TEXT", false, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("table_style", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(sQLiteConnection, "table_style");
                if (tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "table_style(com.disney.wdpro.tangram.config.storage.StyleEntity).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
        };
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramRoomDataBase
    public PageDao createPageDao() {
        PageDao pageDao;
        if (this._pageDao != null) {
            return this._pageDao;
        }
        synchronized (this) {
            try {
                if (this._pageDao == null) {
                    this._pageDao = new PageDao_Impl(this);
                }
                pageDao = this._pageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pageDao;
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramRoomDataBase
    public StyleDao createStyleDao() {
        StyleDao styleDao;
        if (this._styleDao != null) {
            return this._styleDao;
        }
        synchronized (this) {
            try {
                if (this._styleDao == null) {
                    this._styleDao = new StyleDao_Impl(this);
                }
                styleDao = this._styleDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return styleDao;
    }

    @Override // com.disney.wdpro.tangram.config.storage.TangramRoomDataBase
    public TabDao createTabDao() {
        TabDao tabDao;
        if (this._tabDao != null) {
            return this._tabDao;
        }
        synchronized (this) {
            try {
                if (this._tabDao == null) {
                    this._tabDao = new TabDao_Impl(this);
                }
                tabDao = this._tabDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tabDao;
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
        map.put(DataSourceDao.class, DataSourceDao_Impl.getRequiredConverters());
        map.put(PageDao.class, PageDao_Impl.getRequiredConverters());
        map.put(StyleDao.class, StyleDao_Impl.getRequiredConverters());
        map.put(TabDao.class, TabDao_Impl.getRequiredConverters());
        map.put(LoadedVersionDao.class, LoadedVersionDao_Impl.getRequiredConverters());
        return map;
    }
}
