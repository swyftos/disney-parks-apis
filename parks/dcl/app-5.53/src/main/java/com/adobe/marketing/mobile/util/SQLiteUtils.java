package com.adobe.marketing.mobile.util;

import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class SQLiteUtils {
    private static final String LOG_SOURCE = "SQLiteUtils";

    private SQLiteUtils() {
    }

    public static boolean deleteDBFromCacheDir(String str) {
        try {
            File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
            if (applicationCacheDir != null && !StringUtils.isNullOrEmpty(str)) {
                return SQLiteDatabase.deleteDatabase(new File(applicationCacheDir, str));
            }
            return false;
        } catch (Exception unused) {
            Log.debug("MobileCore", LOG_SOURCE, "Failed to delete (%s) in cache folder.", new Object[]{str});
            return false;
        }
    }
}
