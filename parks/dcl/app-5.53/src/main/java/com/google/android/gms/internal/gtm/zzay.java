package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.HttpUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzay extends zzan implements Closeable {
    private static final String zzxj = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER);", "hits2", "hit_id", "hit_time", "hit_url", "hit_string", "hit_app_id");
    private static final String zzxk = String.format("SELECT MAX(%s) FROM %s WHERE 1;", "hit_time", "hits2");
    private final zzaz zzxl;
    private final zzcv zzxm;
    private final zzcv zzxn;

    zzay(zzap zzapVar) {
        super(zzapVar);
        this.zzxm = new zzcv(zzcn());
        this.zzxn = new zzcv(zzcn());
        this.zzxl = new zzaz(this, zzapVar.getContext(), "google_analytics_v4.db");
    }

    @Override // com.google.android.gms.internal.gtm.zzan
    protected final void zzaw() {
    }

    public final void beginTransaction() {
        zzdb();
        getWritableDatabase().beginTransaction();
    }

    public final void setTransactionSuccessful() {
        zzdb();
        getWritableDatabase().setTransactionSuccessful();
    }

    public final void endTransaction() {
        zzdb();
        getWritableDatabase().endTransaction();
    }

    public final void zzc(zzcd zzcdVar) {
        String strZzeu;
        Preconditions.checkNotNull(zzcdVar);
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        Preconditions.checkNotNull(zzcdVar);
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry<String, String> entry : zzcdVar.zzdm().entrySet()) {
            String key = entry.getKey();
            if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key)) {
                builder.appendQueryParameter(key, entry.getValue());
            }
        }
        String encodedQuery = builder.build().getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        if (encodedQuery.length() > 8192) {
            zzco().zza(zzcdVar, "Hit length exceeds the maximum allowed size");
            return;
        }
        int iIntValue = zzby.zzze.get().intValue();
        long jZzdl = zzdl();
        if (jZzdl > iIntValue - 1) {
            List<Long> listZzc = zzc((jZzdl - ((long) iIntValue)) + 1);
            zzd("Store full, deleting hits to make room, count", Integer.valueOf(listZzc.size()));
            zza(listZzc);
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_string", encodedQuery);
        contentValues.put("hit_time", Long.valueOf(zzcdVar.zzfh()));
        contentValues.put("hit_app_id", Integer.valueOf(zzcdVar.zzff()));
        if (zzcdVar.zzfj()) {
            strZzeu = zzbq.zzet();
        } else {
            strZzeu = zzbq.zzeu();
        }
        contentValues.put("hit_url", strZzeu);
        try {
            long jInsert = writableDatabase == null ? writableDatabase.insert("hits2", null, contentValues) : SQLiteInstrumentation.insert(writableDatabase, "hits2", (String) null, contentValues);
            if (jInsert == -1) {
                zzu("Failed to insert a hit (got -1)");
            } else {
                zzb("Hit saved to database. db-id, hit", Long.valueOf(jInsert), zzcdVar);
            }
        } catch (SQLiteException e) {
            zze("Error storing a hit", e);
        }
    }

    private final long zzdl() {
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        return zza("SELECT COUNT(*) FROM hits2", (String[]) null);
    }

    final boolean isEmpty() {
        return zzdl() == 0;
    }

    private final List<Long> zzc(long j) {
        Cursor cursorQuery;
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        if (j <= 0) {
            return Collections.EMPTY_LIST;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {"hit_id"};
                String str = String.format("%s ASC", "hit_id");
                String string = Long.toString(j);
                if (writableDatabase != null) {
                    cursorQuery = SQLiteInstrumentation.query(writableDatabase, "hits2", strArr, (String) null, (String[]) null, (String) null, (String) null, str, string);
                } else {
                    cursorQuery = writableDatabase.query("hits2", strArr, null, null, null, null, str, string);
                }
                cursor = cursorQuery;
                if (cursor.moveToFirst()) {
                    do {
                        arrayList.add(Long.valueOf(cursor.getLong(0)));
                    } while (cursor.moveToNext());
                }
                cursor.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzd("Error selecting hit ids", e);
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            }
        } catch (Throwable th) {
            if (cursor == null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final List<zzcd> zzd(long j) {
        zzay zzayVar;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        Preconditions.checkArgument(j >= 0);
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"};
                String str = String.format("%s ASC", "hit_id");
                String string = Long.toString(j);
                if (writableDatabase != null) {
                    cursorQuery = SQLiteInstrumentation.query(writableDatabase, "hits2", strArr, (String) null, (String[]) null, (String) null, (String) null, str, string);
                } else {
                    try {
                        cursorQuery = writableDatabase.query("hits2", strArr, null, null, null, null, str, string);
                    } catch (SQLiteException e) {
                        sQLiteException = e;
                        zzayVar = this;
                        zzayVar.zze("Error loading hits from the database", sQLiteException);
                        throw sQLiteException;
                    }
                }
                Cursor cursor2 = cursorQuery;
                ArrayList arrayList = new ArrayList();
                if (cursor2.moveToFirst()) {
                    while (true) {
                        long j2 = cursor2.getLong(0);
                        zzayVar = this;
                        try {
                            arrayList.add(new zzcd(zzayVar, this.zzv(cursor2.getString(2)), cursor2.getLong(1), zzcz.zzaj(cursor2.getString(3)), j2, cursor2.getInt(4)));
                            if (!cursor2.moveToNext()) {
                                break;
                            }
                            this = zzayVar;
                        } catch (SQLiteException e2) {
                            e = e2;
                            sQLiteException = e;
                            zzayVar.zze("Error loading hits from the database", sQLiteException);
                            throw sQLiteException;
                        }
                    }
                }
                cursor2.close();
                return arrayList;
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            zzayVar = this;
        }
    }

    public final void zza(List<Long> list) {
        Preconditions.checkNotNull(list);
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("hit_id");
        sb.append(" in (");
        for (int i = 0; i < list.size(); i++) {
            Long l = list.get(i);
            if (l == null || l.longValue() == 0) {
                throw new SQLiteException("Invalid hit id");
            }
            if (i > 0) {
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
            }
            sb.append(l);
        }
        sb.append(")");
        String string = sb.toString();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            zza("Deleting dispatched hits. count", Integer.valueOf(list.size()));
            int iDelete = writableDatabase == null ? writableDatabase.delete("hits2", string, null) : SQLiteInstrumentation.delete(writableDatabase, "hits2", string, (String[]) null);
            if (iDelete != list.size()) {
                zzb("Deleted fewer hits then expected", Integer.valueOf(list.size()), Integer.valueOf(iDelete), string);
            }
        } catch (SQLiteException e) {
            zze("Error deleting hits", e);
            throw e;
        }
    }

    public final void zze(long j) {
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        zza("Deleting hit, id", Long.valueOf(j));
        zza(arrayList);
    }

    public final int zzdr() {
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        if (!this.zzxm.zzj(86400000L)) {
            return 0;
        }
        this.zzxm.start();
        zzq("Deleting stale hits (if any)");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {Long.toString(zzcn().currentTimeMillis() - 2592000000L)};
        int iDelete = writableDatabase == null ? writableDatabase.delete("hits2", "hit_time < ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "hits2", "hit_time < ?", strArr);
        zza("Deleted stale hits, count", Integer.valueOf(iDelete));
        return iDelete;
    }

    public final long zzds() {
        com.google.android.gms.analytics.zzk.zzav();
        zzdb();
        return zza(zzxk, (String[]) null, 0L);
    }

    public final long zza(long j, String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzdb();
        com.google.android.gms.analytics.zzk.zzav();
        return zza("SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{String.valueOf(j), str, str2}, 0L);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003e */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzas> zzf(long j) {
        zzdb();
        com.google.android.gms.analytics.zzk.zzav();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursorQuery = null;
        try {
            String[] strArr = {"cid", "tid", "adid", "hits_count", "params"};
            int iIntValue = zzby.zzzg.get().intValue();
            String strValueOf = String.valueOf(iIntValue);
            String[] strArr2 = {"0"};
            if (writableDatabase != null) {
                cursorQuery = SQLiteInstrumentation.query(writableDatabase, "properties", strArr, "app_uid=?", strArr2, (String) null, (String) null, (String) null, strValueOf);
            } else {
                cursorQuery = writableDatabase.query("properties", strArr, "app_uid=?", strArr2, null, null, null, strValueOf);
            }
            ArrayList arrayList = new ArrayList();
            if (cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    long j2 = cursorQuery.getInt(3);
                    Map<String, String> mapZzw = zzw(cursorQuery.getString(4));
                    if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                        zzc("Read property with empty client id or tracker id", string, string2);
                    } else {
                        arrayList.add(new zzas(0L, string, string2, z, j2, mapZzw));
                    }
                } while (cursorQuery.moveToNext());
            }
            if (arrayList.size() >= iIntValue) {
                zzt("Sending hits to too many properties. Campaign report might be incorrect");
            }
            cursorQuery.close();
            return arrayList;
        } catch (SQLiteException e) {
            zze("Error loading hits from the database", e);
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zzxl.close();
        } catch (SQLiteException e) {
            zze("Sql error closing database", e);
        } catch (IllegalStateException e2) {
            zze("Error closing database", e2);
        }
    }

    private final long zza(String str, String[] strArr) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(str, null) : SQLiteInstrumentation.rawQuery(writableDatabase, str, (String[]) null);
                if (cursorRawQuery.moveToFirst()) {
                    long j = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    private final long zza(String str, String[] strArr, long j) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(writableDatabase, str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j2;
                }
                cursorRawQuery.close();
                return 0L;
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    @VisibleForTesting
    private final Map<String, String> zzv(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            if (!str.startsWith("?")) {
                str = str.length() != 0 ? "?".concat(str) : new String("?");
            }
            return HttpUtils.parse(new URI(str), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing hit parameters", e);
            return new HashMap(0);
        }
    }

    @VisibleForTesting
    private final Map<String, String> zzw(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            String strValueOf = String.valueOf(str);
            return HttpUtils.parse(new URI(strValueOf.length() != 0 ? "?".concat(strValueOf) : new String("?")), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing property parameters", e);
            return new HashMap(0);
        }
    }

    @VisibleForTesting
    final SQLiteDatabase getWritableDatabase() {
        try {
            return this.zzxl.getWritableDatabase();
        } catch (SQLiteException e) {
            zzd("Error opening database", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzdt() {
        return "google_analytics_v4.db";
    }
}
