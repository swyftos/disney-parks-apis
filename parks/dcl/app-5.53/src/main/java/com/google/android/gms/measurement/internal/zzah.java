package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class zzah {
    private static Set<String> zza(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
        sb.append("SELECT * FROM ");
        sb.append(str);
        sb.append(" LIMIT 0");
        String string = sb.toString();
        Cursor cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery(string, null) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, string, (String[]) null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    static void zza(zzeu zzeuVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws SQLiteException {
        if (zzeuVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        if (!zza(zzeuVar, sQLiteDatabase, str)) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str2);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            }
        }
        try {
            Set<String> setZza = zza(sQLiteDatabase, str);
            for (String str4 : str3.split(AnalyticsConstants.ANALYTICS_DELIMITER)) {
                if (!setZza.remove(str4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 35 + String.valueOf(str4).length());
                    sb.append("Table ");
                    sb.append(str);
                    sb.append(" is missing required column: ");
                    sb.append(str4);
                    throw new SQLiteException(sb.toString());
                }
            }
            if (strArr != null) {
                for (int i = 0; i < strArr.length; i += 2) {
                    if (!setZza.remove(strArr[i])) {
                        String str5 = strArr[i + 1];
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase.execSQL(str5);
                        } else {
                            SQLiteInstrumentation.execSQL(sQLiteDatabase, str5);
                        }
                    }
                }
            }
            if (setZza.isEmpty()) {
                return;
            }
            zzeuVar.zzi().zza("Table has extra columns. table, columns", str, TextUtils.join(", ", setZza));
        } catch (SQLiteException e) {
            zzeuVar.zzf().zza("Failed to verify columns on table that was just created", str);
            throw e;
        }
    }

    private static boolean zza(zzeu zzeuVar, SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery;
        if (zzeuVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {AppMeasurementSdk.ConditionalUserProperty.NAME};
                String[] strArr2 = {str};
                if (sQLiteDatabase != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "SQLITE_MASTER", strArr, "name=?", strArr2, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", strArr, "name=?", strArr2, null, null, null);
                }
                cursor = cursorQuery;
                boolean zMoveToFirst = cursor.moveToFirst();
                cursor.close();
                return zMoveToFirst;
            } catch (SQLiteException e) {
                zzeuVar.zzi().zza("Error querying for table", str, e);
                if (cursor == null) {
                    return false;
                }
                cursor.close();
                return false;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
                throw th;
            }
            throw th;
        }
    }

    static void zza(zzeu zzeuVar, SQLiteDatabase sQLiteDatabase) {
        if (zzeuVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            zzeuVar.zzi().zza("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzeuVar.zzi().zza("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzeuVar.zzi().zza("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzeuVar.zzi().zza("Failed to turn on database write permission for owner");
    }
}
