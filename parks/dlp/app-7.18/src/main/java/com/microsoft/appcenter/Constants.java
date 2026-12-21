package com.microsoft.appcenter;

import android.content.Context;
import com.microsoft.appcenter.utils.AppCenterLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class Constants {
    public static boolean APPLICATION_DEBUGGABLE = false;
    public static final String APP_SECRET = "App-Secret";
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String COMMON_SCHEMA_PREFIX_SEPARATOR = ":";
    public static final String DATABASE = "com.microsoft.appcenter.documents";
    public static final int DEFAULT_TRIGGER_INTERVAL = 3000;
    public static String FILES_PATH = null;
    public static final String READONLY_TABLE = "app_documents";
    public static final String USER_TABLE_FORMAT = "user_%s_documents";
    public static final String WRAPPER_SDK_NAME_NDK = "appcenter.ndk";

    public static void loadFromContext(Context context) {
        loadFilesPath(context);
        setDebuggableFlag(context);
    }

    private static void loadFilesPath(Context context) {
        if (context != null) {
            try {
                FILES_PATH = context.getFilesDir().getAbsolutePath();
            } catch (Exception e) {
                AppCenterLog.error("AppCenter", "Exception thrown when accessing the application filesystem", e);
            }
        }
    }

    private static void setDebuggableFlag(Context context) {
        if (context == null || context.getApplicationInfo() == null) {
            return;
        }
        APPLICATION_DEBUGGABLE = (context.getApplicationInfo().flags & 2) > 0;
    }
}
