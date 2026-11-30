package com.adobe.marketing.mobile.util;

import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.io.File;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
            Log.debug(CoreConstants.LOG_TAG, LOG_SOURCE, "Failed to delete (%s) in cache folder.", str);
            return false;
        }
    }
}
