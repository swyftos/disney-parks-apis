package com.adobe.marketing.mobile.internal.util;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SQLiteDatabaseHelper {
    private static final String LOG_PREFIX = "SQLiteDatabaseHelper";

    private SQLiteDatabaseHelper() {
    }

    public static boolean createTableIfNotExist(String str, String str2) {
        try {
            try {
                SQLiteDatabase sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_WRITE);
                if (sQLiteDatabaseOpenDatabase instanceof SQLiteDatabase) {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseOpenDatabase, str2);
                } else {
                    sQLiteDatabaseOpenDatabase.execSQL(str2);
                }
                closeDatabase(sQLiteDatabaseOpenDatabase);
                return true;
            } catch (SQLiteException e) {
                Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("createTableIfNotExists - Error in creating/accessing database (%s).Error: (%s)", str, e.getMessage()), new Object[0]);
                closeDatabase(null);
                return false;
            }
        } catch (Throwable th) {
            closeDatabase(null);
            throw th;
        }
    }

    public static int getTableSize(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_ONLY);
            return (int) sQLiteDatabaseOpenDatabase.compileStatement("Select Count (*) from " + str2).simpleQueryForLong();
        } catch (SQLiteException e) {
            Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("getTableSize - Error in querying table(%s) size from database(%s).Returning 0. Error: (%s)", str2, str, e.getMessage()), new Object[0]);
            return 0;
        } finally {
            closeDatabase(sQLiteDatabaseOpenDatabase);
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0041: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:20:0x0041 */
    public static boolean clearTable(String str, String str2) throws Throwable {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        SQLiteException e;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            try {
                sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_WRITE);
                try {
                    if (!(sQLiteDatabaseOpenDatabase instanceof SQLiteDatabase)) {
                        sQLiteDatabaseOpenDatabase.delete(str2, AdobeNotificationTrackingHelper.ACTION_OPENED, null);
                    } else {
                        SQLiteDatabase sQLiteDatabase3 = sQLiteDatabaseOpenDatabase;
                        SQLiteInstrumentation.delete(sQLiteDatabaseOpenDatabase, str2, AdobeNotificationTrackingHelper.ACTION_OPENED, (String[]) null);
                    }
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                    return true;
                } catch (SQLiteException e2) {
                    e = e2;
                    Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("clearTable - Error in clearing table(%s) from database(%s).Returning false. Error: (%s)", str2, str, e.getMessage()), new Object[0]);
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase2 = sQLiteDatabase;
                closeDatabase(sQLiteDatabase2);
                throw th;
            }
        } catch (SQLiteException e3) {
            sQLiteDatabaseOpenDatabase = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            closeDatabase(sQLiteDatabase2);
            throw th;
        }
    }

    public static SQLiteDatabase openDatabase(String str, DatabaseOpenMode databaseOpenMode) throws SQLiteException {
        if (str == null || str.isEmpty()) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Failed to open database - filepath is null or empty", new Object[0]);
            throw new SQLiteException("Invalid database path. Database path is null or empty.");
        }
        try {
            File parentFile = new File(str).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Creating parent directory (%s)", parentFile.getPath());
                parentFile.mkdirs();
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, databaseOpenMode.mode | 268435472);
            Log.trace(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("openDatabase - Successfully opened the database at path (%s)", str), new Object[0]);
            return sQLiteDatabaseOpenDatabase;
        } catch (Exception unused) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Failed to create parent directory for path (%s)", str);
            throw new SQLiteException("Invalid database path. Unable to create parent directory for database.");
        }
    }

    public static void closeDatabase(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "closeDatabase - Unable to close database, database passed is null.", new Object[0]);
        } else {
            sQLiteDatabase.close();
            Log.trace(CoreConstants.LOG_TAG, LOG_PREFIX, "closeDatabase - Successfully closed the database.", new Object[0]);
        }
    }

    public static boolean process(String str, DatabaseOpenMode databaseOpenMode, DatabaseProcessing databaseProcessing) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = openDatabase(str, databaseOpenMode);
            return databaseProcessing.execute(sQLiteDatabaseOpenDatabase);
        } catch (Exception e) {
            Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, "Failed to open database (%s). Error: %s", str, e.getLocalizedMessage());
        } finally {
            if (sQLiteDatabaseOpenDatabase != null) {
                closeDatabase(sQLiteDatabaseOpenDatabase);
            }
        }
    }

    public enum DatabaseOpenMode {
        READ_ONLY(1),
        READ_WRITE(0);

        final int mode;

        DatabaseOpenMode(int i) {
            this.mode = i;
        }
    }
}
