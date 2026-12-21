package com.adobe.marketing.mobile.services;

import android.content.Context;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class DataQueueService implements DataQueuing {
    private static final String LOG_TAG = "DataQueueService";
    private final Map<String, DataQueue> dataQueueCache = new HashMap();

    DataQueueService() {
    }

    @Override // com.adobe.marketing.mobile.services.DataQueuing
    public DataQueue getDataQueue(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.warning(ServiceConstants.LOG_TAG, LOG_TAG, "Failed to create DataQueue, database name is null", new Object[0]);
            return null;
        }
        DataQueue dataQueue = this.dataQueueCache.get(str);
        if (dataQueue != null) {
            return dataQueue;
        }
        synchronized (this) {
            try {
                DataQueue dataQueue2 = this.dataQueueCache.get(str);
                if (dataQueue2 == null) {
                    File fileOpenOrMigrateExistingDataQueue = openOrMigrateExistingDataQueue(str);
                    if (fileOpenOrMigrateExistingDataQueue == null) {
                        Log.warning(ServiceConstants.LOG_TAG, LOG_TAG, "Failed to create DataQueue for database (%s).", str);
                        return null;
                    }
                    SQLiteDataQueue sQLiteDataQueue = new SQLiteDataQueue(str, fileOpenOrMigrateExistingDataQueue.getPath());
                    this.dataQueueCache.put(str, sQLiteDataQueue);
                    dataQueue2 = sQLiteDataQueue;
                }
                return dataQueue2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private File openOrMigrateExistingDataQueue(String str) {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Failed to create DataQueue for database (%s), the ApplicationContext is null", str);
            return null;
        }
        String strRemoveRelativePath = FileUtils.removeRelativePath(str);
        File databasePath = applicationContext.getDatabasePath(strRemoveRelativePath);
        if (!databasePath.exists()) {
            try {
                File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
                if (applicationCacheDir != null) {
                    File file = new File(applicationCacheDir, strRemoveRelativePath);
                    if (file.exists()) {
                        FileUtils.moveFile(file, databasePath);
                        Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Successfully moved DataQueue for database (%s) from cache directory to database directory", str);
                    }
                }
            } catch (Exception unused) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Failed to move DataQueue for database (%s) from cache directory to database directory", str);
                return databasePath;
            }
        }
        return databasePath;
    }
}
