package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.sqlite.CursorWrapper;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzlm;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzad extends zzkg {
    private static final String[] zzb = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] zzc = {AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzd = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
    private static final String[] zze = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zzf = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzg = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final zzae zzj;
    private final zzkc zzk;

    zzad(zzkj zzkjVar) {
        super(zzkjVar);
        this.zzk = new zzkc(zzm());
        this.zzj = new zzae(this, zzn(), "google_app_measurement.db");
    }

    @Override // com.google.android.gms.measurement.internal.zzkg
    protected final boolean zze() {
        return false;
    }

    public final void zzf() {
        zzak();
        c_().beginTransaction();
    }

    public final void b_() {
        zzak();
        c_().setTransactionSuccessful();
    }

    public final void zzh() {
        zzak();
        c_().endTransaction();
    }

    private final long zzb(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                zzr().zzf().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    private final long zza(String str, String[] strArr, long j) {
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j2;
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Database error", str, e);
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
    final SQLiteDatabase c_() {
        zzd();
        try {
            return this.zzj.getWritableDatabase();
        } catch (SQLiteException e) {
            zzr().zzi().zza("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Multi-variable type inference failed */
    public final zzak zza(String str, String str2) {
        Cursor cursor;
        Cursor cursorQuery;
        Boolean boolValueOf;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"));
        CursorWrapper cursorWrapper = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                String[] strArr2 = {str, str2};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "events", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("events", strArr, "app_id=? and name=?", strArr2, null, null, null);
                }
                cursor = cursorQuery;
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j = cursor.getLong(0);
                    long j2 = cursor.getLong(1);
                    long j3 = cursor.getLong(2);
                    long j4 = cursor.isNull(3) ? 0L : cursor.getLong(3);
                    Long lValueOf = cursor.isNull(4) ? null : Long.valueOf(cursor.getLong(4));
                    Long lValueOf2 = cursor.isNull(5) ? null : Long.valueOf(cursor.getLong(5));
                    Long lValueOf3 = cursor.isNull(6) ? null : Long.valueOf(cursor.getLong(6));
                    if (cursor.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursor.getLong(7) == 1);
                    }
                    zzak zzakVar = new zzak(str, str2, j, j2, cursor.isNull(8) ? 0L : cursor.getLong(8), j3, j4, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursor.moveToNext()) {
                        zzr().zzf().zza("Got multiple records for event aggregates, expected one. appId", zzeu.zza(str));
                    }
                    cursor.close();
                    return zzakVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzr().zzf().zza("Error querying events. appId", zzeu.zza(str), zzo().zza(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursorWrapper = "current_bundle_count";
                if (cursorWrapper != 0) {
                    cursorWrapper.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursorWrapper != 0) {
                cursorWrapper.close();
            }
            throw th;
        }
    }

    public final void zza(zzak zzakVar) {
        long jInsertWithOnConflict;
        Preconditions.checkNotNull(zzakVar);
        zzd();
        zzak();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzakVar.zza);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzakVar.zzb);
        contentValues.put("lifetime_count", Long.valueOf(zzakVar.zzc));
        contentValues.put("current_bundle_count", Long.valueOf(zzakVar.zzd));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzakVar.zzf));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzakVar.zzg));
        contentValues.put("last_bundled_day", zzakVar.zzh);
        contentValues.put("last_sampled_complex_event_id", zzakVar.zzi);
        contentValues.put("last_sampling_rate", zzakVar.zzj);
        contentValues.put("current_session_count", Long.valueOf(zzakVar.zze));
        Boolean bool = zzakVar.zzk;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "events", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("events", null, contentValues, 5);
            }
            if (jInsertWithOnConflict == -1) {
                zzr().zzf().zza("Failed to insert/update event aggregates (got -1). appId", zzeu.zza(zzakVar.zza));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing event aggregates. appId", zzeu.zza(zzakVar.zza), e);
        }
    }

    public final void zzb(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                SQLiteInstrumentation.delete(sQLiteDatabaseC_, "user_attributes", "app_id=? and name=?", strArr);
            } else {
                sQLiteDatabaseC_.delete("user_attributes", "app_id=? and name=?", strArr);
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting user property. appId", zzeu.zza(str), zzo().zzc(str2), e);
        }
    }

    public final boolean zza(zzks zzksVar) {
        long jInsertWithOnConflict;
        Preconditions.checkNotNull(zzksVar);
        zzd();
        zzak();
        if (zzc(zzksVar.zza, zzksVar.zzc) == null) {
            if (zzkr.zza(zzksVar.zzc)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzksVar.zza}) >= zzt().zzd(zzksVar.zza)) {
                    return false;
                }
            } else if (!"_npa".equals(zzksVar.zzc) && zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzksVar.zza, zzksVar.zzb}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzksVar.zza);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ORIGIN, zzksVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzksVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzksVar.zzd));
        zza(contentValues, "value", zzksVar.zze);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "user_attributes", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("user_attributes", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert/update user property (got -1). appId", zzeu.zza(zzksVar.zza));
            return true;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing user property. appId", zzeu.zza(zzksVar.zza), e);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    public final zzks zzc(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {"set_timestamp", "value", AppMeasurementSdk.ConditionalUserProperty.ORIGIN};
            String[] strArr2 = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
            } else {
                cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr, "app_id=? and name=?", strArr2, null, null, null);
            }
            cursor = cursorQuery;
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        zzks zzksVar = new zzks(str3, cursor.getString(2), str4, cursor.getLong(0), zza(cursor, 1));
                        if (cursor.moveToNext()) {
                            zzr().zzf().zza("Got multiple records for user property, expected one. appId", zzeu.zza(str3));
                        }
                        cursor.close();
                        return zzksVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str;
            str4 = str2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
                throw th;
            }
            throw th;
        }
        zzr().zzf().zza("Error querying user property. appId", zzeu.zza(str3), zzo().zzc(str4), e);
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:? A[SYNTHETIC] */
    public final List<zzks> zza(String str) throws Throwable {
        Throwable th;
        String str2;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {AppMeasurementSdk.ConditionalUserProperty.NAME, AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "set_timestamp", "value"};
            String[] strArr2 = {str};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr, "app_id=?", strArr2, (String) null, (String) null, "rowid", "1000");
            } else {
                cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr, "app_id=?", strArr2, null, null, "rowid", "1000");
            }
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j = cursorQuery.getLong(2);
                        Object objZza = zza(cursorQuery, 3);
                        if (objZza == null) {
                            zzr().zzf().zza("Read invalid user property value, ignoring it. appId", zzeu.zza(str));
                            str2 = str;
                        } else {
                            str2 = str;
                            arrayList.add(new zzks(str2, str3, string, j, objZza));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str = str2;
                        } catch (SQLiteException e) {
                            e = e;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str2 = str;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
                throw th;
            }
            throw th;
        }
        zzr().zzf().zza("Error querying user properties. appId", zzeu.zza(str2), e);
        if (!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zze(str2, zzaq.zzcs)) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        List<zzks> list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x013b  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00b3: MOVE (r8 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:30:0x00b3 */
    public final List<zzks> zza(String str, String str2, String str3) throws Throwable {
        String str4;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList();
        Cursor cursor3 = null;
        try {
            try {
                try {
                    ArrayList arrayList2 = new ArrayList(3);
                    arrayList2.add(str);
                    StringBuilder sb = new StringBuilder("app_id=?");
                    if (TextUtils.isEmpty(str2)) {
                        str4 = str2;
                    } else {
                        str4 = str2;
                        try {
                            arrayList2.add(str4);
                            sb.append(" and origin=?");
                        } catch (SQLiteException e) {
                            e = e;
                            cursor2 = null;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(String.valueOf(str3).concat("*"));
                        sb.append(" and name glob ?");
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                    SQLiteDatabase sQLiteDatabaseC_ = c_();
                    String[] strArr2 = {AppMeasurementSdk.ConditionalUserProperty.NAME, "set_timestamp", "value", AppMeasurementSdk.ConditionalUserProperty.ORIGIN};
                    String string = sb.toString();
                    if (sQLiteDatabaseC_ != null) {
                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr2, string, strArr, (String) null, (String) null, "rowid", "1001");
                    } else {
                        cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
                    }
                    cursor2 = cursorQuery;
                    try {
                        if (!cursor2.moveToFirst()) {
                            cursor2.close();
                            return arrayList;
                        }
                        while (arrayList.size() < 1000) {
                            String string2 = cursor2.getString(0);
                            long j = cursor2.getLong(1);
                            this = this;
                            try {
                                Object objZza = this.zza(cursor2, 2);
                                String string3 = cursor2.getString(3);
                                if (objZza == null) {
                                    try {
                                        this.zzr().zzf().zza("(2)Read invalid user property value, ignoring it", zzeu.zza(str), string3, str3);
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        str4 = string3;
                                    }
                                } else {
                                    arrayList.add(new zzks(str, string3, string2, j, objZza));
                                }
                                if (!cursor2.moveToNext()) {
                                    cursor2.close();
                                    return arrayList;
                                }
                                str4 = string3;
                            } catch (SQLiteException e3) {
                                e = e3;
                            }
                        }
                        zzr().zzf().zza("Read more than the max allowed user properties, ignoring excess", 1000);
                        cursor2.close();
                        return arrayList;
                    } catch (SQLiteException e4) {
                        e = e4;
                        this = this;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor3 = cursor;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SQLiteException e5) {
            e = e5;
            str4 = str2;
        }
        this.zzr().zzf().zza("(2)Error querying user properties", zzeu.zza(str), str4, e);
        if (!com.google.android.gms.internal.measurement.zzku.zzb() || !this.zzt().zze(str, zzaq.zzcs)) {
            if (cursor2 != null) {
                cursor2.close();
            }
            return null;
        }
        List<zzks> list = Collections.EMPTY_LIST;
        if (cursor2 != null) {
            cursor2.close();
        }
        return list;
    }

    public final boolean zza(zzw zzwVar) {
        long jInsertWithOnConflict;
        Preconditions.checkNotNull(zzwVar);
        zzd();
        zzak();
        if (zzc(zzwVar.zza, zzwVar.zzc.zza) == null && zzb("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzwVar.zza}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzwVar.zza);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ORIGIN, zzwVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzwVar.zzc.zza);
        zza(contentValues, "value", zzwVar.zzc.zza());
        contentValues.put("active", Boolean.valueOf(zzwVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzwVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzwVar.zzh));
        zzp();
        contentValues.put("timed_out_event", zzkr.zza((Parcelable) zzwVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzwVar.zzd));
        zzp();
        contentValues.put("triggered_event", zzkr.zza((Parcelable) zzwVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzwVar.zzc.zzb));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzwVar.zzj));
        zzp();
        contentValues.put("expired_event", zzkr.zza((Parcelable) zzwVar.zzk));
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "conditional_properties", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("conditional_properties", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert/update conditional user property (got -1)", zzeu.zza(zzwVar.zza));
            return true;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing conditional user property", zzeu.zza(zzwVar.zza), e);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0123  */
    public final zzw zzd(String str, String str2) throws Throwable {
        String str3;
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "value", "active", AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"};
            String[] strArr2 = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "conditional_properties", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
            } else {
                cursorQuery = sQLiteDatabaseC_.query("conditional_properties", strArr, "app_id=? and name=?", strArr2, null, null, null);
            }
            cursor = cursorQuery;
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(0);
                    Object objZza = zza(cursor, 1);
                    boolean z = cursor.getInt(2) != 0;
                    String string2 = cursor.getString(3);
                    long j = cursor.getLong(4);
                    zzkn zzknVarZzg = zzg();
                    byte[] blob = cursor.getBlob(5);
                    Parcelable.Creator<zzao> creator = zzao.CREATOR;
                    zzao zzaoVar = (zzao) zzknVarZzg.zza(blob, creator);
                    str3 = str2;
                    try {
                        zzw zzwVar = new zzw(str, string, new zzkq(str3, cursor.getLong(8), objZza, string), cursor.getLong(6), z, string2, zzaoVar, j, (zzao) zzg().zza(cursor.getBlob(7), creator), cursor.getLong(9), (zzao) zzg().zza(cursor.getBlob(10), creator));
                        if (cursor.moveToNext()) {
                            zzr().zzf().zza("Got multiple records for conditional property, expected one", zzeu.zza(str), zzo().zzc(str3));
                        }
                        cursor.close();
                        return zzwVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str2;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        zzr().zzf().zza("Error querying conditional property", zzeu.zza(str), zzo().zzc(str3), e);
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public final int zze(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                return SQLiteInstrumentation.delete(sQLiteDatabaseC_, "conditional_properties", "app_id=? and name=?", strArr);
            }
            return sQLiteDatabaseC_.delete("conditional_properties", "app_id=? and name=?", strArr);
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting conditional property", zzeu.zza(str), zzo().zzc(str2), e);
            return 0;
        }
    }

    public final List<zzw> zzb(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return zza(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List<zzw> zza(String str, String[] strArr) {
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr2 = {"app_id", AppMeasurementSdk.ConditionalUserProperty.ORIGIN, AppMeasurementSdk.ConditionalUserProperty.NAME, "value", "active", AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "conditional_properties", strArr2, str, strArr, (String) null, (String) null, "rowid", "1001");
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                }
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objZza = zza(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j = cursorQuery.getLong(6);
                    zzkn zzknVarZzg = zzg();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzao> creator = zzao.CREATOR;
                    zzao zzaoVar = (zzao) zzknVarZzg.zza(blob, creator);
                    arrayList.add(new zzw(string, string2, new zzkq(string3, cursorQuery.getLong(10), objZza, string2), cursorQuery.getLong(8), z, string4, zzaoVar, j, (zzao) zzg().zza(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzao) zzg().zza(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                zzr().zzf().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error querying conditional user property value", e);
                List<zzw> list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final zzf zzb(String str) {
        zzad zzadVar;
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "ssaid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id"};
            String[] strArr2 = {str};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
            } else {
                cursorQuery = sQLiteDatabaseC_.query("apps", strArr, "app_id=?", strArr2, null, null, null);
            }
            cursor = cursorQuery;
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    zzadVar = this;
                    try {
                        zzf zzfVar = new zzf(zzadVar.zza.zzs(), str);
                        zzfVar.zza(cursor.getString(0));
                        zzfVar.zzb(cursor.getString(1));
                        zzfVar.zze(cursor.getString(2));
                        zzfVar.zzg(cursor.getLong(3));
                        zzfVar.zza(cursor.getLong(4));
                        zzfVar.zzb(cursor.getLong(5));
                        zzfVar.zzg(cursor.getString(6));
                        zzfVar.zzh(cursor.getString(7));
                        zzfVar.zzd(cursor.getLong(8));
                        zzfVar.zze(cursor.getLong(9));
                        zzfVar.zza(cursor.isNull(10) || cursor.getInt(10) != 0);
                        zzfVar.zzj(cursor.getLong(11));
                        zzfVar.zzk(cursor.getLong(12));
                        zzfVar.zzl(cursor.getLong(13));
                        zzfVar.zzm(cursor.getLong(14));
                        zzfVar.zzh(cursor.getLong(15));
                        zzfVar.zzi(cursor.getLong(16));
                        zzfVar.zzc(cursor.isNull(17) ? -2147483648L : cursor.getInt(17));
                        zzfVar.zzf(cursor.getString(18));
                        zzfVar.zzo(cursor.getLong(19));
                        zzfVar.zzn(cursor.getLong(20));
                        zzfVar.zzi(cursor.getString(21));
                        long j = 0;
                        if (!zzadVar.zzt().zza(zzaq.zzcl)) {
                            zzfVar.zzp(cursor.isNull(22) ? 0L : cursor.getLong(22));
                        }
                        zzfVar.zzb(cursor.isNull(23) || cursor.getInt(23) != 0);
                        zzfVar.zzc(cursor.isNull(24) || cursor.getInt(24) != 0);
                        zzfVar.zzc(cursor.getString(25));
                        if (!cursor.isNull(26)) {
                            j = cursor.getLong(26);
                        }
                        zzfVar.zzf(j);
                        if (!cursor.isNull(27)) {
                            zzfVar.zza(Arrays.asList(cursor.getString(27).split(AnalyticsConstants.ANALYTICS_DELIMITER, -1)));
                        }
                        if (zzlm.zzb() && zzadVar.zzt().zze(str, zzaq.zzbn)) {
                            zzfVar.zzd(cursor.getString(28));
                        }
                        zzfVar.zzb();
                        if (cursor.moveToNext()) {
                            zzadVar.zzr().zzf().zza("Got multiple records for app, expected one. appId", zzeu.zza(str));
                        }
                        cursor.close();
                        return zzfVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzadVar = this;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            zzadVar = this;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
        zzadVar.zzr().zzf().zza("Error querying app. appId", zzeu.zza(str), e);
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public final void zza(zzf zzfVar) {
        Preconditions.checkNotNull(zzfVar);
        zzd();
        zzak();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzfVar.zzc());
        contentValues.put("app_instance_id", zzfVar.zzd());
        contentValues.put("gmp_app_id", zzfVar.zze());
        contentValues.put("resettable_device_id_hash", zzfVar.zzh());
        contentValues.put("last_bundle_index", Long.valueOf(zzfVar.zzs()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzfVar.zzj()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzfVar.zzk()));
        contentValues.put("app_version", zzfVar.zzl());
        contentValues.put("app_store", zzfVar.zzn());
        contentValues.put("gmp_version", Long.valueOf(zzfVar.zzo()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzfVar.zzp()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzfVar.zzr()));
        contentValues.put("day", Long.valueOf(zzfVar.zzw()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzfVar.zzx()));
        contentValues.put("daily_events_count", Long.valueOf(zzfVar.zzy()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzfVar.zzz()));
        contentValues.put("config_fetched_time", Long.valueOf(zzfVar.zzt()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzfVar.zzu()));
        contentValues.put("app_version_int", Long.valueOf(zzfVar.zzm()));
        contentValues.put("firebase_instance_id", zzfVar.zzi());
        contentValues.put("daily_error_events_count", Long.valueOf(zzfVar.zzab()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzfVar.zzaa()));
        contentValues.put("health_monitor_sample", zzfVar.zzac());
        contentValues.put("android_id", Long.valueOf(zzfVar.zzae()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzfVar.zzaf()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(zzfVar.zzag()));
        contentValues.put("admob_app_id", zzfVar.zzf());
        contentValues.put("dynamite_version", Long.valueOf(zzfVar.zzq()));
        if (zzfVar.zzai() != null) {
            if (zzfVar.zzai().size() == 0) {
                zzr().zzi().zza("Safelisted events should not be an empty list. appId", zzfVar.zzc());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, zzfVar.zzai()));
            }
        }
        if (zzlm.zzb() && zzt().zze(zzfVar.zzc(), zzaq.zzbn)) {
            contentValues.put("ga_app_id", zzfVar.zzg());
        }
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {zzfVar.zzc()};
            if ((sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.update("apps", contentValues, "app_id = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabaseC_, "apps", contentValues, "app_id = ?", strArr)) == 0) {
                if ((sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.insertWithOnConflict("apps", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "apps", (String) null, contentValues, 5)) == -1) {
                    zzr().zzf().zza("Failed to insert/update app (got -1). appId", zzeu.zza(zzfVar.zzc()));
                }
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing app. appId", zzeu.zza(zzfVar.zzc()), e);
        }
    }

    public final long zzc(String str) {
        int iDelete;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {str, String.valueOf(Math.max(0, Math.min(1000000, zzt().zzb(str, zzaq.zzo))))};
            if (sQLiteDatabaseC_ != null) {
                iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
            } else {
                iDelete = sQLiteDatabaseC_.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
            }
            return iDelete;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting over the limit events. appId", zzeu.zza(str), e);
            return 0L;
        }
    }

    public final zzac zza(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return zza(j, str, 1L, false, false, z3, false, z5);
    }

    public final zzac zza(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        String[] strArr = {str};
        zzac zzacVar = new zzac();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr2 = {"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"};
                String[] strArr3 = {str};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr2, "app_id=?", strArr3, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("apps", strArr2, "app_id=?", strArr3, null, null, null);
                }
                if (!cursorQuery.moveToFirst()) {
                    zzr().zzi().zza("Not updating daily counts, app is not known. appId", zzeu.zza(str));
                    cursorQuery.close();
                    return zzacVar;
                }
                if (cursorQuery.getLong(0) == j) {
                    zzacVar.zzb = cursorQuery.getLong(1);
                    zzacVar.zza = cursorQuery.getLong(2);
                    zzacVar.zzc = cursorQuery.getLong(3);
                    zzacVar.zzd = cursorQuery.getLong(4);
                    zzacVar.zze = cursorQuery.getLong(5);
                }
                if (z) {
                    zzacVar.zzb += j2;
                }
                if (z2) {
                    zzacVar.zza += j2;
                }
                if (z3) {
                    zzacVar.zzc += j2;
                }
                if (z4) {
                    zzacVar.zzd += j2;
                }
                if (z5) {
                    zzacVar.zze += j2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(zzacVar.zza));
                contentValues.put("daily_events_count", Long.valueOf(zzacVar.zzb));
                contentValues.put("daily_conversions_count", Long.valueOf(zzacVar.zzc));
                contentValues.put("daily_error_events_count", Long.valueOf(zzacVar.zzd));
                contentValues.put("daily_realtime_events_count", Long.valueOf(zzacVar.zze));
                if (sQLiteDatabaseC_ == null) {
                    sQLiteDatabaseC_.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    SQLiteInstrumentation.update(sQLiteDatabaseC_, "apps", contentValues, "app_id=?", strArr);
                }
                cursorQuery.close();
                return zzacVar;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error updating daily counts. appId", zzeu.zza(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return zzacVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:23:0x005a */
    public final byte[] zzd(String str) throws Throwable {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        Cursor cursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = {"remote_config"};
                String[] strArr2 = {str};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("apps", strArr, "app_id=?", strArr2, null, null, null);
                }
                cursor = cursorQuery;
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    byte[] blob = cursor.getBlob(0);
                    if (cursor.moveToNext()) {
                        zzr().zzf().zza("Got multiple records for app config, expected one. appId", zzeu.zza(str));
                    }
                    cursor.close();
                    return blob;
                } catch (SQLiteException e) {
                    e = e;
                    zzr().zzf().zza("Error querying remote config. appId", zzeu.zza(str), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor3 != null) {
                cursor3.close();
                throw th;
            }
            throw th;
        }
    }

    public final boolean zza(com.google.android.gms.internal.measurement.zzcb.zzg zzgVar, boolean z) {
        zzd();
        zzak();
        Preconditions.checkNotNull(zzgVar);
        Preconditions.checkNotEmpty(zzgVar.zzx());
        Preconditions.checkState(zzgVar.zzk());
        zzv();
        long jCurrentTimeMillis = zzm().currentTimeMillis();
        if (zzgVar.zzl() < jCurrentTimeMillis - zzy.zzk() || zzgVar.zzl() > zzy.zzk() + jCurrentTimeMillis) {
            zzr().zzi().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzeu.zza(zzgVar.zzx()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzgVar.zzl()));
        }
        try {
            byte[] bArrZzc = zzg().zzc(zzgVar.zzbi());
            zzr().zzx().zza("Saving bundle, size", Integer.valueOf(bArrZzc.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzgVar.zzx());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzgVar.zzl()));
            contentValues.put("data", bArrZzc);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzgVar.zzaz()) {
                contentValues.put("retry_count", Integer.valueOf(zzgVar.zzba()));
            }
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                if ((sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.insert("queue", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseC_, "queue", (String) null, contentValues)) != -1) {
                    return true;
                }
                zzr().zzf().zza("Failed to insert bundle (got -1). appId", zzeu.zza(zzgVar.zzx()));
                return false;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error storing bundle. appId", zzeu.zza(zzgVar.zzx()), e);
                return false;
            }
        } catch (IOException e2) {
            zzr().zzf().zza("Data loss. Failed to serialize bundle. appId", zzeu.zza(zzgVar.zzx()), e2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    public final String d_() throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor2 = null;
        try {
            if (sQLiteDatabaseC_ != null) {
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select app_id from queue order by has_realtime desc, rowid asc limit 1;", (String[]) null);
            } else {
                cursorRawQuery = sQLiteDatabaseC_.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            }
            try {
                if (cursorRawQuery.moveToFirst()) {
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                }
                cursorRawQuery.close();
                return null;
            } catch (SQLiteException e) {
                cursor = cursorRawQuery;
                e = e;
                try {
                    zzr().zzf().zza("Database error getting next bundle app id", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorRawQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean zzk() {
        return zzb("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    public final List<Pair<com.google.android.gms.internal.measurement.zzcb.zzg, Long>> zza(String str, int i, int i2) {
        Cursor cursorQuery;
        zzd();
        zzak();
        Preconditions.checkArgument(i > 0);
        Preconditions.checkArgument(i2 > 0);
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = {"rowid", "data", "retry_count"};
                String[] strArr2 = {str};
                String strValueOf = String.valueOf(i);
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "queue", strArr, "app_id=?", strArr2, (String) null, (String) null, "rowid", strValueOf);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("queue", strArr, "app_id=?", strArr2, null, null, "rowid", strValueOf);
                }
                Cursor cursor2 = cursorQuery;
                if (!cursor2.moveToFirst()) {
                    List<Pair<com.google.android.gms.internal.measurement.zzcb.zzg, Long>> list = Collections.EMPTY_LIST;
                    cursor2.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                do {
                    long j = cursor2.getLong(0);
                    try {
                        byte[] bArrZzb = zzg().zzb(cursor2.getBlob(1));
                        if (!arrayList.isEmpty() && bArrZzb.length + length > i2) {
                            break;
                        }
                        try {
                            com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVar = (com.google.android.gms.internal.measurement.zzcb.zzg.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzcb.zzg.zzbf(), bArrZzb);
                            if (!cursor2.isNull(2)) {
                                zzaVar.zzi(cursor2.getInt(2));
                            }
                            length += bArrZzb.length;
                            arrayList.add(Pair.create((com.google.android.gms.internal.measurement.zzcb.zzg) ((com.google.android.gms.internal.measurement.zzfo) zzaVar.zzv()), Long.valueOf(j)));
                        } catch (IOException e) {
                            zzr().zzf().zza("Failed to merge queued bundle. appId", zzeu.zza(str), e);
                        }
                        if (!cursor2.moveToNext()) {
                            break;
                        }
                    } catch (IOException e2) {
                        zzr().zzf().zza("Failed to unzip queued bundle. appId", zzeu.zza(str), e2);
                    }
                } while (length <= i2);
                cursor2.close();
                return arrayList;
            } catch (SQLiteException e3) {
                zzr().zzf().zza("Error querying bundles. appId", zzeu.zza(str), e3);
                List<Pair<com.google.android.gms.internal.measurement.zzcb.zzg, Long>> list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
                throw th;
            }
            throw th;
        }
    }

    final void zzv() {
        zzd();
        zzak();
        if (zzam()) {
            long jZza = zzs().zzf.zza();
            long jElapsedRealtime = zzm().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jZza) > zzaq.zzx.zza(null).longValue()) {
                zzs().zzf.zza(jElapsedRealtime);
                zzd();
                zzak();
                if (zzam()) {
                    SQLiteDatabase sQLiteDatabaseC_ = c_();
                    String[] strArr = {String.valueOf(zzm().currentTimeMillis()), String.valueOf(zzy.zzk())};
                    int iDelete = sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseC_, "queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr);
                    if (iDelete > 0) {
                        zzr().zzx().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @VisibleForTesting
    final void zza(List<Long> list) {
        zzd();
        zzak();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzam()) {
            String strJoin = TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, list);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 80);
            sb2.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb2.append(string);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (zzb(sb2.toString(), (String[]) null) > 0) {
                zzr().zzi().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                String string2 = sb3.toString();
                if (sQLiteDatabaseC_ == null) {
                    sQLiteDatabaseC_.execSQL(string2);
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseC_, string2);
                }
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error incrementing retry count. error", e);
            }
        }
    }

    private final boolean zza(String str, int i, com.google.android.gms.internal.measurement.zzbt.zzb zzbVar) {
        long jInsertWithOnConflict;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (TextUtils.isEmpty(zzbVar.zzc())) {
            zzr().zzi().zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzeu.zza(str), Integer.valueOf(i), String.valueOf(zzbVar.zza() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] bArrZzbi = zzbVar.zzbi();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzbVar.zza() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put("event_name", zzbVar.zzc());
        contentValues.put("session_scoped", zzbVar.zzj() ? Boolean.valueOf(zzbVar.zzk()) : null);
        contentValues.put("data", bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "event_filters", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("event_filters", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert event filter (got -1). appId", zzeu.zza(str));
            return true;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing event filter. appId", zzeu.zza(str), e);
            return false;
        }
    }

    private final boolean zza(String str, int i, com.google.android.gms.internal.measurement.zzbt.zze zzeVar) {
        long jInsertWithOnConflict;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (TextUtils.isEmpty(zzeVar.zzc())) {
            zzr().zzi().zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzeu.zza(str), Integer.valueOf(i), String.valueOf(zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null));
            return false;
        }
        byte[] bArrZzbi = zzeVar.zzbi();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null);
        contentValues.put("property_name", zzeVar.zzc());
        contentValues.put("session_scoped", zzeVar.zzg() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put("data", bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "property_filters", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("property_filters", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert property filter (got -1). appId", zzeu.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing property filter. appId", zzeu.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> zzf(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException sQLiteException;
        Cursor cursor;
        Cursor cursorQuery;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor2 = null;
        try {
            String[] strArr = {"audience_id", "data"};
            String[] strArr2 = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "event_filters", strArr, "app_id=? AND event_name=?", strArr2, (String) null, (String) null, (String) null);
            } else {
                cursorQuery = sQLiteDatabaseC_.query("event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbt.zzb zzbVar = (com.google.android.gms.internal.measurement.zzbt.zzb) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzbt.zzb.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzbt.zzb.zzl(), cursorQuery.getBlob(1))).zzv());
                        int i = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), arrayList);
                        }
                        arrayList.add(zzbVar);
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge filter. appId", zzeu.zza(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                cursor = cursorQuery;
                sQLiteException = e2;
                try {
                    zzr().zzf().zza("Database error querying filters. appId", zzeu.zza(str), sQLiteException);
                    if (!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> map2 = Collections.EMPTY_MAP;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return map2;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            sQLiteException = e3;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> zze(String str) {
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {"audience_id", "data"};
                String[] strArr2 = {str};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "event_filters", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("event_filters", strArr, "app_id=?", strArr2, null, null, null);
                }
                Cursor cursor2 = cursorQuery;
                if (!cursor2.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> map = Collections.EMPTY_MAP;
                    cursor2.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbt.zzb zzbVar = (com.google.android.gms.internal.measurement.zzbt.zzb) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzbt.zzb.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzbt.zzb.zzl(), cursor2.getBlob(1))).zzv());
                        if (zzbVar.zzf()) {
                            int i = cursor2.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), arrayList);
                            }
                            arrayList.add(zzbVar);
                        }
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge filter. appId", zzeu.zza(str), e);
                    }
                } while (cursor2.moveToNext());
                cursor2.close();
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzr().zzf().zza("Database error querying filters. appId", zzeu.zza(str), e2);
            Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> map2 = Collections.EMPTY_MAP;
            if (0 != 0) {
                cursor.close();
            }
            return map2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zze>> zzg(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException sQLiteException;
        Cursor cursor;
        Cursor cursorQuery;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor2 = null;
        try {
            String[] strArr = {"audience_id", "data"};
            String[] strArr2 = {str, str2};
            if (sQLiteDatabaseC_ != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "property_filters", strArr, "app_id=? AND property_name=?", strArr2, (String) null, (String) null, (String) null);
            } else {
                cursorQuery = sQLiteDatabaseC_.query("property_filters", strArr, "app_id=? AND property_name=?", strArr2, null, null, null);
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zze>> map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbt.zze zzeVar = (com.google.android.gms.internal.measurement.zzbt.zze) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzbt.zze.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzbt.zze.zzi(), cursorQuery.getBlob(1))).zzv());
                        int i = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), arrayList);
                        }
                        arrayList.add(zzeVar);
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge filter", zzeu.zza(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                cursor = cursorQuery;
                sQLiteException = e2;
                try {
                    zzr().zzf().zza("Database error querying filters. appId", zzeu.zza(str), sQLiteException);
                    if (!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zze>> map2 = Collections.EMPTY_MAP;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return map2;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            sQLiteException = e3;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    final Map<Integer, List<Integer>> zzf(String str) throws Throwable {
        Cursor cursorRawQuery;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        ?? r2 = 0;
        try {
            try {
                String[] strArr = {str, str};
                if (sQLiteDatabaseC_ != null) {
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr);
                } else {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        Map<Integer, List<Integer>> map = Collections.EMPTY_MAP;
                        cursorRawQuery.close();
                        return map;
                    }
                    do {
                        int i = cursorRawQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    return arrayMap;
                } catch (SQLiteException e) {
                    e = e;
                    zzr().zzf().zza("Database error querying scoped filters. appId", zzeu.zza(str), e);
                    if (!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    Map<Integer, List<Integer>> map2 = Collections.EMPTY_MAP;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return map2;
                }
            } catch (Throwable th) {
                th = th;
                r2 = sQLiteDatabaseC_;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
    }

    private final boolean zzb(String str, List<Integer> list) {
        Preconditions.checkNotEmpty(str);
        zzak();
        zzd();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        try {
            long jZzb = zzb("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, zzt().zzb(str, zzaq.zzae)));
            if (jZzb <= iMax) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Integer num = list.get(i);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String strJoin = TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 140);
            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb2.append(string);
            sb2.append(" order by rowid desc limit -1 offset ?)");
            String string2 = sb2.toString();
            String[] strArr = {str, Integer.toString(iMax)};
            return (sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.delete("audience_filter_values", string2, strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseC_, "audience_filter_values", string2, strArr)) > 0;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Database error querying filters. appId", zzeu.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0056: MOVE (r8 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:23:0x0055 */
    final Map<Integer, com.google.android.gms.internal.measurement.zzcb.zzi> zzg(String str) throws Throwable {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorQuery;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor3 = null;
        try {
            try {
                String[] strArr = {"audience_id", "current_results"};
                String[] strArr2 = {str};
                if (sQLiteDatabaseC_ != null) {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "audience_filter_values", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                } else {
                    cursorQuery = sQLiteDatabaseC_.query("audience_filter_values", strArr, "app_id=?", strArr2, null, null, null);
                }
                cursor = cursorQuery;
                try {
                    if (!cursor.moveToFirst()) {
                        if (com.google.android.gms.internal.measurement.zzku.zzb() && zzt().zze(str, zzaq.zzcs)) {
                            Map<Integer, com.google.android.gms.internal.measurement.zzcb.zzi> map = Collections.EMPTY_MAP;
                            cursor.close();
                            return map;
                        }
                        cursor.close();
                        return null;
                    }
                    ArrayMap arrayMap = new ArrayMap();
                    do {
                        int i = cursor.getInt(0);
                        try {
                            arrayMap.put(Integer.valueOf(i), (com.google.android.gms.internal.measurement.zzcb.zzi) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzcb.zzi.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzcb.zzi.zzi(), cursor.getBlob(1))).zzv()));
                        } catch (IOException e) {
                            zzr().zzf().zza("Failed to merge filter results. appId, audienceId, error", zzeu.zza(str), Integer.valueOf(i), e);
                        }
                    } while (cursor.moveToNext());
                    cursor.close();
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzr().zzf().zza("Database error querying filter results. appId", zzeu.zza(str), e);
                    if (!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, com.google.android.gms.internal.measurement.zzcb.zzi> map2 = Collections.EMPTY_MAP;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return map2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor3 != null) {
                cursor3.close();
                throw th;
            }
            throw th;
        }
    }

    private static void zza(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (obj instanceof Double) {
                contentValues.put(str, (Double) obj);
                return;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    @VisibleForTesting
    private final Object zza(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            zzr().zzf().zza("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type == 4) {
            zzr().zzf().zza("Loaded invalid blob type value, ignoring it");
            return null;
        }
        zzr().zzf().zza("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
        return null;
    }

    public final long zzw() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    @VisibleForTesting
    protected final long zzh(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        sQLiteDatabaseC_.beginTransaction();
        long j = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
                sb.append("select ");
                sb.append(str2);
                sb.append(" from app2 where app_id=?");
                long jZza = zza(sb.toString(), new String[]{str}, -1L);
                if (jZza == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "app2", (String) null, contentValues, 5) == -1) {
                        zzr().zzf().zza("Failed to insert column (got -1). appId", zzeu.zza(str), str2);
                        return -1L;
                    }
                    jZza = 0;
                    zzr().zzf().zza("Error inserting column. appId", zzeu.zza(str), str2, e);
                    return j;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put(str2, Long.valueOf(1 + jZza));
                    if (SQLiteInstrumentation.update(sQLiteDatabaseC_, "app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        zzr().zzf().zza("Failed to update column (got 0). appId", zzeu.zza(str), str2);
                        return -1L;
                    }
                    sQLiteDatabaseC_.setTransactionSuccessful();
                    return jZza;
                } catch (SQLiteException e) {
                    e = e;
                    j = jZza;
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
        } finally {
            sQLiteDatabaseC_.endTransaction();
        }
    }

    public final long zzx() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public final long zza(com.google.android.gms.internal.measurement.zzcb.zzg zzgVar) throws IOException {
        zzd();
        zzak();
        Preconditions.checkNotNull(zzgVar);
        Preconditions.checkNotEmpty(zzgVar.zzx());
        byte[] bArrZzbi = zzgVar.zzbi();
        long jZza = zzg().zza(bArrZzbi);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzgVar.zzx());
        contentValues.put("metadata_fingerprint", Long.valueOf(jZza));
        contentValues.put("metadata", bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ == null) {
                sQLiteDatabaseC_.insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jZza;
            }
            SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "raw_events_metadata", (String) null, contentValues, 4);
            return jZza;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing raw event metadata. appId", zzeu.zza(zzgVar.zzx()), e);
            throw e;
        }
    }

    public final boolean zzy() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean zzz() {
        return zzb("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    public final long zzh(String str) {
        Preconditions.checkNotEmpty(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    public final String zza(long j) throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {String.valueOf(j)};
            if (sQLiteDatabaseC_ != null) {
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr);
            } else {
                cursorRawQuery = sQLiteDatabaseC_.rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr);
            }
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    zzr().zzx().zza("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                cursor = cursorRawQuery;
                e = e;
                try {
                    zzr().zzf().zza("Error selecting expired configs", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorRawQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final long zzaa() {
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                cursorRawQuery = sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.rawQuery("select rowid from raw_events order by rowid desc limit 1;", null) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select rowid from raw_events order by rowid desc limit 1;", (String[]) null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error querying raw events", e);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x003e: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:17:0x003e */
    public final Pair<com.google.android.gms.internal.measurement.zzcb.zzc, Long> zza(String str, Long l) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = {str, String.valueOf(l)};
                if (sQLiteDatabaseC_ != null) {
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr);
                } else {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzr().zzx().zza("Main event not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        Pair<com.google.android.gms.internal.measurement.zzcb.zzc, Long> pairCreate = Pair.create((com.google.android.gms.internal.measurement.zzcb.zzc) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzcb.zzc.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzcb.zzc.zzj(), cursorRawQuery.getBlob(0))).zzv()), Long.valueOf(cursorRawQuery.getLong(1)));
                        cursorRawQuery.close();
                        return pairCreate;
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge main event. appId, eventId", zzeu.zza(str), l, e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzr().zzf().zza("Error selecting main event", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final boolean zza(String str, Long l, long j, com.google.android.gms.internal.measurement.zzcb.zzc zzcVar) {
        long jInsertWithOnConflict;
        zzd();
        zzak();
        Preconditions.checkNotNull(zzcVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l);
        byte[] bArrZzbi = zzcVar.zzbi();
        zzr().zzx().zza("Saving complex main event, appId, data size", zzo().zza(str), Integer.valueOf(bArrZzbi.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "main_event_params", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("main_event_params", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert complex main event (got -1). appId", zzeu.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing complex main event. appId", zzeu.zza(str), e);
            return false;
        }
    }

    final boolean zza(String str, Bundle bundle) {
        long jInsertWithOnConflict;
        zzd();
        zzak();
        byte[] bArrZzbi = zzg().zza(new zzal(this.zzy, "", str, "dep", 0L, 0L, bundle)).zzbi();
        zzr().zzx().zza("Saving default event parameters, appId, data size", zzo().zza(str), Integer.valueOf(bArrZzbi.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (sQLiteDatabaseC_ != null) {
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "default_event_params", (String) null, contentValues, 5);
            } else {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("default_event_params", null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert default event parameters (got -1). appId", zzeu.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing default event parameters. appId", zzeu.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x003b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:17:0x003b */
    public final Bundle zzi(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = {str};
                if (sQLiteDatabaseC_ != null) {
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select parameters from default_event_params where app_id=?", strArr);
                } else {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select parameters from default_event_params where app_id=?", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzr().zzx().zza("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.zzcb.zzc zzcVar = (com.google.android.gms.internal.measurement.zzcb.zzc) ((com.google.android.gms.internal.measurement.zzfo) ((com.google.android.gms.internal.measurement.zzcb.zzc.zza) zzkn.zza(com.google.android.gms.internal.measurement.zzcb.zzc.zzj(), cursorRawQuery.getBlob(0))).zzv());
                        zzg();
                        List<com.google.android.gms.internal.measurement.zzcb.zze> listZza = zzcVar.zza();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.zzcb.zze zzeVar : listZza) {
                            String strZzb = zzeVar.zzb();
                            if (zzeVar.zzi()) {
                                bundle.putDouble(strZzb, zzeVar.zzj());
                            } else if (zzeVar.zzg()) {
                                bundle.putFloat(strZzb, zzeVar.zzh());
                            } else if (zzeVar.zzc()) {
                                bundle.putString(strZzb, zzeVar.zzd());
                            } else if (zzeVar.zze()) {
                                bundle.putLong(strZzb, zzeVar.zzf());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to retrieve default event parameters. appId", zzeu.zza(str), e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzr().zzf().zza("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final boolean zza(zzal zzalVar, long j, boolean z) {
        zzd();
        zzak();
        Preconditions.checkNotNull(zzalVar);
        Preconditions.checkNotEmpty(zzalVar.zza);
        byte[] bArrZzbi = zzg().zza(zzalVar).zzbi();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzalVar.zza);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzalVar.zzb);
        contentValues.put("timestamp", Long.valueOf(zzalVar.zzc));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put("data", bArrZzbi);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if ((sQLiteDatabaseC_ == null ? sQLiteDatabaseC_.insert("raw_events", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseC_, "raw_events", (String) null, contentValues)) != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert raw event (got -1). appId", zzeu.zza(zzalVar.zza));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing raw event. appId", zzeu.zza(zzalVar.zza), e);
            return false;
        }
    }

    final void zza(String str, List<com.google.android.gms.internal.measurement.zzbt.zza> list) {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(list);
        for (int i = 0; i < list.size(); i++) {
            com.google.android.gms.internal.measurement.zzbt.zza.C0055zza c0055zzaZzbl = list.get(i).zzbl();
            if (c0055zzaZzbl.zzb() != 0) {
                for (int i2 = 0; i2 < c0055zzaZzbl.zzb(); i2++) {
                    com.google.android.gms.internal.measurement.zzbt.zzb.zza zzaVarZzbl = c0055zzaZzbl.zzb(i2).zzbl();
                    com.google.android.gms.internal.measurement.zzbt.zzb.zza zzaVar = (com.google.android.gms.internal.measurement.zzbt.zzb.zza) ((com.google.android.gms.internal.measurement.zzfo.zza) zzaVarZzbl.clone());
                    String strZzb = zzgw.zzb(zzaVarZzbl.zza());
                    if (strZzb != null) {
                        zzaVar.zza(strZzb);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    for (int i3 = 0; i3 < zzaVarZzbl.zzb(); i3++) {
                        com.google.android.gms.internal.measurement.zzbt.zzc zzcVarZza = zzaVarZzbl.zza(i3);
                        String strZza = zzgz.zza(zzcVarZza.zzh());
                        if (strZza != null) {
                            zzaVar.zza(i3, (com.google.android.gms.internal.measurement.zzbt.zzc) ((com.google.android.gms.internal.measurement.zzfo) zzcVarZza.zzbl().zza(strZza).zzv()));
                            z2 = true;
                        }
                    }
                    if (z2) {
                        c0055zzaZzbl = c0055zzaZzbl.zza(i2, zzaVar);
                        list.set(i, (com.google.android.gms.internal.measurement.zzbt.zza) ((com.google.android.gms.internal.measurement.zzfo) c0055zzaZzbl.zzv()));
                    }
                }
            }
            if (c0055zzaZzbl.zza() != 0) {
                for (int i4 = 0; i4 < c0055zzaZzbl.zza(); i4++) {
                    com.google.android.gms.internal.measurement.zzbt.zze zzeVarZza = c0055zzaZzbl.zza(i4);
                    String strZza2 = zzgy.zza(zzeVarZza.zzc());
                    if (strZza2 != null) {
                        c0055zzaZzbl = c0055zzaZzbl.zza(i4, zzeVarZza.zzbl().zza(strZza2));
                        list.set(i, (com.google.android.gms.internal.measurement.zzbt.zza) ((com.google.android.gms.internal.measurement.zzfo) c0055zzaZzbl.zzv()));
                    }
                }
            }
        }
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        sQLiteDatabaseC_.beginTransaction();
        try {
            zzak();
            zzd();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase sQLiteDatabaseC_2 = c_();
            String[] strArr = {str};
            if (sQLiteDatabaseC_2 == null) {
                sQLiteDatabaseC_2.delete("property_filters", "app_id=?", strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseC_2, "property_filters", "app_id=?", strArr);
            }
            String[] strArr2 = {str};
            if (sQLiteDatabaseC_2 == null) {
                sQLiteDatabaseC_2.delete("event_filters", "app_id=?", strArr2);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseC_2, "event_filters", "app_id=?", strArr2);
            }
            for (com.google.android.gms.internal.measurement.zzbt.zza zzaVar2 : list) {
                zzak();
                zzd();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzaVar2);
                if (!zzaVar2.zza()) {
                    zzr().zzi().zza("Audience with no ID. appId", zzeu.zza(str));
                } else {
                    int iZzb = zzaVar2.zzb();
                    Iterator<com.google.android.gms.internal.measurement.zzbt.zzb> it = zzaVar2.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zza()) {
                                zzr().zzi().zza("Event filter with no ID. Audience definition ignored. appId, audienceId", zzeu.zza(str), Integer.valueOf(iZzb));
                                break;
                            }
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.zzbt.zze> it2 = zzaVar2.zzc().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().zza()) {
                                        zzr().zzi().zza("Property filter with no ID. Audience definition ignored. appId, audienceId", zzeu.zza(str), Integer.valueOf(iZzb));
                                        break;
                                    }
                                } else {
                                    Iterator<com.google.android.gms.internal.measurement.zzbt.zzb> it3 = zzaVar2.zze().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!zza(str, iZzb, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<com.google.android.gms.internal.measurement.zzbt.zze> it4 = zzaVar2.zzc().iterator();
                                        while (it4.hasNext()) {
                                            if (!zza(str, iZzb, it4.next())) {
                                                z = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        zzak();
                                        zzd();
                                        Preconditions.checkNotEmpty(str);
                                        SQLiteDatabase sQLiteDatabaseC_3 = c_();
                                        String[] strArr3 = {str, String.valueOf(iZzb)};
                                        if (sQLiteDatabaseC_3 == null) {
                                            sQLiteDatabaseC_3.delete("property_filters", "app_id=? and audience_id=?", strArr3);
                                        } else {
                                            SQLiteInstrumentation.delete(sQLiteDatabaseC_3, "property_filters", "app_id=? and audience_id=?", strArr3);
                                        }
                                        String[] strArr4 = {str, String.valueOf(iZzb)};
                                        if (sQLiteDatabaseC_3 != null) {
                                            SQLiteInstrumentation.delete(sQLiteDatabaseC_3, "event_filters", "app_id=? and audience_id=?", strArr4);
                                            break;
                                        } else {
                                            sQLiteDatabaseC_3.delete("event_filters", "app_id=? and audience_id=?", strArr4);
                                            break;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.zzbt.zza zzaVar3 : list) {
                arrayList.add(zzaVar3.zza() ? Integer.valueOf(zzaVar3.zzb()) : null);
            }
            zzb(str, arrayList);
            sQLiteDatabaseC_.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseC_.endTransaction();
        }
    }

    @VisibleForTesting
    private final boolean zzam() {
        return zzn().getDatabasePath("google_app_measurement.db").exists();
    }
}
