package com.venuenext.vncoredata.data.storage;

import android.app.Application;
import android.graphics.Bitmap;
import com.venuenext.vncoredata.data.storage.database.SQLiteStorage;
import com.venuenext.vncoredata.data.storage.file.FileStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class Storage {
    private static Storage instance;
    private Application context;
    private FileStorage fileStorage;
    protected Map<String, StorageUtil.KeyMapEntry> itemsMapping;
    private SQLiteStorage sqliteStorage;

    private Storage(Application application, SQLiteStorage sQLiteStorage, FileStorage fileStorage, Map<String, StorageUtil.KeyMapEntry> map) {
        this.context = application;
        this.sqliteStorage = sQLiteStorage;
        this.fileStorage = fileStorage;
        this.itemsMapping = map;
    }

    private Object getFromFile(String str, Map<String, Object> map) {
        return this.fileStorage.getData(str, map);
    }

    private Object getFromSQLite(String str, Map<String, Object> map) {
        return this.sqliteStorage.get(str, map);
    }

    public static Storage getInstance() {
        return instance;
    }

    private StorageUtil.KeyMapEntry getStorageType(StorageKey storageKey) {
        return this.itemsMapping.get(storageKey.getName());
    }

    public static void initInstance(Application application, FileStorage.StorageListener storageListener) {
        SQLiteStorage sQLiteStorageCreate = SQLiteStorage.create(application);
        instance = new Storage(application, sQLiteStorageCreate, FileStorage.initInstance(application, sQLiteStorageCreate, storageListener), new HashMap());
    }

    private void putInFile(String str, Map<String, Object> map, Object obj) {
        this.fileStorage.setData(str, map, obj);
    }

    private void putInSQLite(String str, Map<String, Object> map, Object obj) {
        this.sqliteStorage.put(str, map, obj);
    }

    public void activate() {
        applyMapping();
        this.sqliteStorage.activate();
        this.fileStorage.activate();
    }

    protected void applyMapping() {
        Map<String, StorageUtil.KeyMapEntry> map = this.itemsMapping;
        StorageUtil.StorageType storageType = StorageUtil.StorageType.FILE;
        map.put(StorageUtil.StorageKeyNames.ENVIRONMENT, new StorageUtil.KeyMapEntry(storageType, FileStorage.DataType.ENVIRONMENT.name()));
        this.itemsMapping.put(StorageUtil.StorageKeyNames.IMAGE, new StorageUtil.KeyMapEntry(storageType, FileStorage.DataType.IMAGE.name()));
        Map<String, StorageUtil.KeyMapEntry> map2 = this.itemsMapping;
        StorageUtil.StorageType storageType2 = StorageUtil.StorageType.SQLITE;
        map2.put("user_oauth_token", new StorageUtil.KeyMapEntry(storageType2, "user_oauth_token"));
        this.itemsMapping.put("user_oauth_token_secret", new StorageUtil.KeyMapEntry(storageType2, "user_oauth_token_secret"));
        this.itemsMapping.put("user_uuid", new StorageUtil.KeyMapEntry(storageType2, "user_uuid"));
        this.itemsMapping.put("external_secret_id", new StorageUtil.KeyMapEntry(storageType2, "external_secret_id"));
        this.itemsMapping.put("current_venue_name", new StorageUtil.KeyMapEntry(storageType2, "current_venue_name"));
        this.itemsMapping.put("current_meridian_environment", new StorageUtil.KeyMapEntry(storageType2, "current_meridian_environment"));
    }

    public void clearSQLiteStorage() {
        SQLiteStorage sQLiteStorage = this.sqliteStorage;
        if (sQLiteStorage != null) {
            sQLiteStorage.deleteAllEncrypted();
        }
    }

    public Object get(StorageKey storageKey) {
        StorageUtil.KeyMapEntry storageType = getStorageType(storageKey);
        StorageUtil.StorageType storageType2 = storageType.getStorageType();
        String internalStorageKey = storageType.getInternalStorageKey();
        Map<String, Object> params = storageKey.getParams();
        if (storageType2 == StorageUtil.StorageType.FILE) {
            return getFromFile(internalStorageKey, params);
        }
        if (storageType2 == StorageUtil.StorageType.SQLITE) {
            return getFromSQLite(internalStorageKey, params);
        }
        return null;
    }

    public Bitmap getImage(String str) {
        HashMap map = new HashMap();
        map.put("url", str);
        return (Bitmap) get(new StorageKey(StorageUtil.StorageKeyNames.IMAGE, map));
    }

    public boolean isEmpty() {
        return this.sqliteStorage.isEmpty();
    }

    public void put(StorageKey storageKey, Object obj) {
        StorageUtil.KeyMapEntry storageType = getStorageType(storageKey);
        StorageUtil.StorageType storageType2 = storageType.getStorageType();
        String internalStorageKey = storageType.getInternalStorageKey();
        Map<String, Object> params = storageKey.getParams();
        if (storageType2 == StorageUtil.StorageType.FILE) {
            putInFile(internalStorageKey, params, obj);
        } else if (storageType2 == StorageUtil.StorageType.SQLITE) {
            putInSQLite(internalStorageKey, params, obj);
        }
    }

    public void putImage(String str, Bitmap bitmap) {
        HashMap map = new HashMap();
        map.put("url", str);
        put(new StorageKey(StorageUtil.StorageKeyNames.IMAGE, map), bitmap);
    }

    public Object get(String str) {
        return get(new StorageKey(str));
    }

    public void put(String str, Object obj) {
        put(new StorageKey(str), obj);
    }
}
