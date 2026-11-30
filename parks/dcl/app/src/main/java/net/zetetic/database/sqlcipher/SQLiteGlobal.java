package net.zetetic.database.sqlcipher;

import android.os.StatFs;
import com.inmobile.BuildConfig;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteGlobal {
    private static int sDefaultPageSize = 4096;
    private static final Object sLock = new Object();
    private static int sWALConnectionPoolSize = 10;

    public static int getJournalSizeLimit() {
        return 10000;
    }

    private static native int nativeReleaseMemory();

    private SQLiteGlobal() {
    }

    public static int getDefaultPageSize() {
        synchronized (sLock) {
            try {
                if (sDefaultPageSize == 0) {
                    sDefaultPageSize = new StatFs("/data").getBlockSize();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 4096;
    }

    public static String getDefaultJournalMode() {
        return "delete";
    }

    public static String getDefaultSyncMode() {
        return BuildConfig.FLAVOR_guarded;
    }

    public static String getWALSyncMode() {
        return BuildConfig.FLAVOR_guarded;
    }

    public static int getWALAutoCheckpoint() {
        return Math.max(1, 1000);
    }

    public static int getWALConnectionPoolSize() {
        return sWALConnectionPoolSize;
    }
}
