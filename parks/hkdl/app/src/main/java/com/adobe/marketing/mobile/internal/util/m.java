package com.adobe.marketing.mobile.internal.util;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import ed.t;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class m {

    public enum a {
        READ_ONLY(1),
        READ_WRITE(0);

        final int mode;

        a(int i) {
            this.mode = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static boolean a(String str, String str2) throws Throwable {
        SQLiteDatabase sQLiteDatabaseE;
        SQLiteException e;
        Object obj;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabaseE = e(str, a.READ_WRITE);
                try {
                    if (sQLiteDatabaseE == null) {
                        sQLiteDatabaseE.delete(str2, "1", null);
                    } else {
                        SQLiteInstrumentation.delete(sQLiteDatabaseE, str2, "1", (String[]) null);
                    }
                    b(sQLiteDatabaseE);
                    str = 1;
                    return true;
                } catch (SQLiteException e2) {
                    e = e2;
                    obj = str;
                    t.f("MobileCore", "SQLiteDatabaseHelper", String.format("clearTable - Error in clearing table(%s) from database(%s).Returning false. Error: (%s)", str2, obj, e.getMessage()), new Object[0]);
                    b(sQLiteDatabaseE);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseE;
                b(sQLiteDatabase);
                throw th;
            }
        } catch (SQLiteException e3) {
            sQLiteDatabaseE = null;
            e = e3;
            obj = str;
        } catch (Throwable th2) {
            th = th2;
            b(sQLiteDatabase);
            throw th;
        }
    }

    public static void b(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            t.a("MobileCore", "SQLiteDatabaseHelper", "closeDatabase - Unable to close database, database passed is null.", new Object[0]);
        } else {
            sQLiteDatabase.close();
            t.e("MobileCore", "SQLiteDatabaseHelper", "closeDatabase - Successfully closed the database.", new Object[0]);
        }
    }

    public static boolean c(String str, String str2) {
        try {
            try {
                SQLiteDatabase sQLiteDatabaseE = e(str, a.READ_WRITE);
                if (sQLiteDatabaseE == null) {
                    sQLiteDatabaseE.execSQL(str2);
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseE, str2);
                }
                b(sQLiteDatabaseE);
                return true;
            } catch (SQLiteException e) {
                t.f("MobileCore", "SQLiteDatabaseHelper", String.format("createTableIfNotExists - Error in creating/accessing database (%s).Error: (%s)", str, e.getMessage()), new Object[0]);
                b(null);
                return false;
            }
        } catch (Throwable th) {
            b(null);
            throw th;
        }
    }

    public static int d(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseE = null;
        try {
            sQLiteDatabaseE = e(str, a.READ_ONLY);
            return (int) sQLiteDatabaseE.compileStatement("Select Count (*) from " + str2).simpleQueryForLong();
        } catch (SQLiteException e) {
            t.f("MobileCore", "SQLiteDatabaseHelper", String.format("getTableSize - Error in querying table(%s) size from database(%s).Returning 0. Error: (%s)", str2, str, e.getMessage()), new Object[0]);
            return 0;
        } finally {
            b(sQLiteDatabaseE);
        }
    }

    public static SQLiteDatabase e(String str, a aVar) throws SQLiteException {
        if (str == null || str.isEmpty()) {
            t.a("MobileCore", "SQLiteDatabaseHelper", "openDatabase - Failed to open database - filepath is null or empty", new Object[0]);
            throw new SQLiteException("Invalid database path. Database path is null or empty.");
        }
        try {
            File parentFile = new File(str).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                t.a("MobileCore", "SQLiteDatabaseHelper", "openDatabase - Creating parent directory (%s)", parentFile.getPath());
                parentFile.mkdirs();
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, aVar.mode | 268435472);
            t.e("MobileCore", "SQLiteDatabaseHelper", String.format("openDatabase - Successfully opened the database at path (%s)", str), new Object[0]);
            return sQLiteDatabaseOpenDatabase;
        } catch (Exception unused) {
            t.a("MobileCore", "SQLiteDatabaseHelper", "openDatabase - Failed to create parent directory for path (%s)", str);
            throw new SQLiteException("Invalid database path. Unable to create parent directory for database.");
        }
    }

    public static boolean f(String str, a aVar, d dVar) {
        SQLiteDatabase sQLiteDatabaseE = null;
        try {
            sQLiteDatabaseE = e(str, aVar);
            return dVar.a(sQLiteDatabaseE);
        } catch (Exception e) {
            t.f("MobileCore", "SQLiteDatabaseHelper", "Failed to open database (%s). Error: %s", str, e.getLocalizedMessage());
        } finally {
            if (sQLiteDatabaseE != null) {
                b(sQLiteDatabaseE);
            }
        }
    }
}
