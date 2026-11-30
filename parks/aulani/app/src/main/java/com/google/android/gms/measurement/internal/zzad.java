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
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zznm;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzad extends zzkl {
    private static final String[] zzb = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] zzc = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzd = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
    private static final String[] zze = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zzf = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzg = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final zzae zzj;
    private final zzkh zzk;

    zzad(zzkk zzkkVar) {
        super(zzkkVar);
        this.zzk = new zzkh(zzm());
        this.zzj = new zzae(this, zzn(), "google_app_measurement.db");
    }

    @Override // com.google.android.gms.measurement.internal.zzkl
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
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor = null;
        try {
            try {
                if (sQLiteDatabaseC_ instanceof SQLiteDatabase) {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, str, strArr);
                } else {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery(str, strArr);
                }
                Cursor cursor2 = cursorRawQuery;
                if (cursor2.moveToFirst()) {
                    long j = cursor2.getLong(0);
                    if (cursor2 != null) {
                        cursor2.close();
                    }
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

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    private final long zza(String str, String[] strArr, long j) {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor = null;
        try {
            try {
                if (sQLiteDatabaseC_ instanceof SQLiteDatabase) {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, str, strArr);
                } else {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery(str, strArr);
                }
                cursor = cursorRawQuery;
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return j;
                }
                long j2 = cursor.getLong(0);
                if (cursor != null) {
                    cursor.close();
                }
                return j2;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    final SQLiteDatabase c_() {
        zzd();
        try {
            return this.zzj.getWritableDatabase();
        } catch (SQLiteException e) {
            zzr().zzi().zza("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    public final zzak zza(String str, String str2) {
        String str3;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        Boolean boolValueOf;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"));
        Cursor cursor3 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String[] strArr2 = {str, str2};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("events", strArr, "app_id=? and name=?", strArr2, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "events", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
            }
            cursor = cursorQuery;
            try {
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
                long j = cursor.getLong(0);
                long j2 = cursor.getLong(1);
                long j3 = cursor.getLong(2);
                long j4 = 0;
                long j5 = cursor.isNull(3) ? 0L : cursor.getLong(3);
                Long lValueOf = cursor.isNull(4) ? null : Long.valueOf(cursor.getLong(4));
                Long lValueOf2 = cursor.isNull(5) ? null : Long.valueOf(cursor.getLong(5));
                Long lValueOf3 = cursor.isNull(6) ? null : Long.valueOf(cursor.getLong(6));
                if (cursor.isNull(7)) {
                    boolValueOf = null;
                } else {
                    try {
                        try {
                            boolValueOf = Boolean.valueOf(cursor.getLong(7) == 1);
                        } catch (SQLiteException e) {
                            e = e;
                            str3 = str2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor3 = cursor;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th;
                    }
                }
                if (!cursor.isNull(8)) {
                    j4 = cursor.getLong(8);
                }
                cursor2 = cursor;
                Long l = lValueOf2;
                str3 = str2;
                try {
                    zzak zzakVar = new zzak(str, str3, j, j2, j4, j3, j5, lValueOf, l, lValueOf3, boolValueOf);
                    if (cursor2.moveToNext()) {
                        zzr().zzf().zza("Got multiple records for event aggregates, expected one. appId", zzez.zza(str));
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return zzakVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    cursor = cursor2;
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor2;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                str3 = str2;
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str3 = str2;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        zzr().zzf().zza("Error querying events. appId", zzez.zza(str), zzo().zza(str3), e);
        if (cursor != null) {
            cursor.close();
        }
        return null;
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
        contentValues.put("last_exempt_from_sampling", (zzakVar.zzk == null || !zzakVar.zzk.booleanValue()) ? null : 1L);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("events", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "events", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict == -1) {
                zzr().zzf().zza("Failed to insert/update event aggregates (got -1). appId", zzez.zza(zzakVar.zza));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing event aggregates. appId", zzez.zza(zzakVar.zza), e);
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                sQLiteDatabaseC_.delete("user_attributes", "app_id=? and name=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                SQLiteInstrumentation.delete(sQLiteDatabaseC_, "user_attributes", "app_id=? and name=?", strArr);
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting user property. appId", zzez.zza(str), zzo().zzc(str2), e);
        }
    }

    public final boolean zza(zzkt zzktVar) {
        long jInsertWithOnConflict;
        Preconditions.checkNotNull(zzktVar);
        zzd();
        zzak();
        if (zzc(zzktVar.zza, zzktVar.zzc) == null) {
            if (zzkw.zza(zzktVar.zzc)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzktVar.zza}) >= zzt().zzd(zzktVar.zza)) {
                    return false;
                }
            } else if (!"_npa".equals(zzktVar.zzc) && zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzktVar.zza, zzktVar.zzb}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzktVar.zza);
        contentValues.put("origin", zzktVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzktVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzktVar.zzd));
        zza(contentValues, AppMeasurementSdk.ConditionalUserProperty.VALUE, zzktVar.zze);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("user_attributes", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "user_attributes", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict == -1) {
                zzr().zzf().zza("Failed to insert/update user property (got -1). appId", zzez.zza(zzktVar.zza));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing user property. appId", zzez.zza(zzktVar.zza), e);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:? A[SYNTHETIC] */
    public final zzkt zzc(String str, String str2) {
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
            String[] strArr = {"set_timestamp", AppMeasurementSdk.ConditionalUserProperty.VALUE, "origin"};
            String[] strArr2 = {str, str2};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr, "app_id=? and name=?", strArr2, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
            }
            cursor = cursorQuery;
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        zzkt zzktVar = new zzkt(str3, cursor.getString(2), str4, cursor.getLong(0), zza(cursor, 1));
                        if (cursor.moveToNext()) {
                            zzr().zzf().zza("Got multiple records for user property, expected one. appId", zzez.zza(str3));
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        return zzktVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str;
                    str4 = str2;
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
        zzr().zzf().zza("Error querying user property. appId", zzez.zza(str3), zzo().zzc(str4), e);
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f3: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:53:0x00f3 */
    public final List<zzkt> zza(String str) throws Throwable {
        zzad zzadVar;
        String str2;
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
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                int i = 0;
                int i2 = 1;
                int i3 = 2;
                int i4 = 3;
                String[] strArr = {AppMeasurementSdk.ConditionalUserProperty.NAME, "origin", "set_timestamp", AppMeasurementSdk.ConditionalUserProperty.VALUE};
                String[] strArr2 = {str};
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr, "app_id=?", strArr2, null, null, "rowid", "1000");
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr, "app_id=?", strArr2, (String) null, (String) null, "rowid", "1000");
                }
                cursor = cursorQuery;
                try {
                    if (cursor.moveToFirst()) {
                        while (true) {
                            String string = cursor.getString(i);
                            String string2 = cursor.getString(i2);
                            if (string2 == null) {
                                string2 = "";
                            }
                            long j = cursor.getLong(i3);
                            zzadVar = this;
                            try {
                                Object objZza = zzadVar.zza(cursor, i4);
                                if (objZza == null) {
                                    zzadVar.zzr().zzf().zza("Read invalid user property value, ignoring it. appId", zzez.zza(str));
                                    str2 = str;
                                } else {
                                    str2 = str;
                                    arrayList.add(new zzkt(str2, string2, string, j, objZza));
                                }
                                try {
                                    if (!cursor.moveToNext()) {
                                        break;
                                    }
                                    i4 = i4;
                                    i2 = i2;
                                    i3 = i3;
                                    i = i;
                                } catch (SQLiteException e) {
                                    e = e;
                                    zzadVar.zzr().zzf().zza("Error querying user properties. appId", zzez.zza(str2), e);
                                    if (zznm.zzb()) {
                                    }
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return null;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                str2 = str;
                                zzadVar.zzr().zzf().zza("Error querying user properties. appId", zzez.zza(str2), e);
                                if (zznm.zzb() || !zzadVar.zzt().zze(str2, zzaq.zzcs)) {
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return null;
                                }
                                List<zzkt> listEmptyList = Collections.emptyList();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return listEmptyList;
                            }
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                    } else if (cursor != null) {
                        cursor.close();
                        return arrayList;
                    }
                    return arrayList;
                } catch (SQLiteException e3) {
                    e = e3;
                    zzadVar = this;
                }
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            zzadVar = this;
            str2 = str;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
                cursor3.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    public final List<zzkt> zza(String str, String str2, String str3) throws Throwable {
        String str4;
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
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
                        cursor = null;
                        this.zzr().zzf().zza("(2)Error querying user properties", zzez.zza(str), str4, e);
                        if (zznm.zzb()) {
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(String.valueOf(str3).concat("*"));
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                int i = 0;
                int i2 = 1;
                int i3 = 2;
                String[] strArr2 = {AppMeasurementSdk.ConditionalUserProperty.NAME, "set_timestamp", AppMeasurementSdk.ConditionalUserProperty.VALUE, "origin"};
                String string = sb.toString();
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorQuery = sQLiteDatabaseC_.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "user_attributes", strArr2, string, strArr, (String) null, (String) null, "rowid", "1001");
                }
                cursor = cursorQuery;
                try {
                    try {
                        if (cursor.moveToFirst()) {
                            while (true) {
                                try {
                                    if (arrayList.size() >= 1000) {
                                        zzr().zzf().zza("Read more than the max allowed user properties, ignoring excess", 1000);
                                        break;
                                    }
                                    String string2 = str4;
                                    try {
                                        String string3 = cursor.getString(i);
                                        int i4 = i;
                                        int i5 = i2;
                                        long j = cursor.getLong(i5);
                                        this = this;
                                        int i6 = i3;
                                        try {
                                            Object objZza = this.zza(cursor, i6);
                                            string2 = cursor.getString(3);
                                            if (objZza == null) {
                                                this.zzr().zzf().zza("(2)Read invalid user property value, ignoring it", zzez.zza(str), string2, str3);
                                            } else {
                                                arrayList.add(new zzkt(str, string2, string3, j, objZza));
                                            }
                                            if (!cursor.moveToNext()) {
                                                break;
                                            }
                                            str4 = string2;
                                            i = i4;
                                            i3 = i6;
                                            i2 = i5;
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            str4 = string2;
                                            this.zzr().zzf().zza("(2)Error querying user properties", zzez.zza(str), str4, e);
                                            if (zznm.zzb() || !this.zzt().zze(str, zzaq.zzcs)) {
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                return null;
                                            }
                                            List<zzkt> listEmptyList = Collections.emptyList();
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            return listEmptyList;
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        this = this;
                                    }
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    this = this;
                                }
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                        } else if (cursor != null) {
                            cursor.close();
                            return arrayList;
                        }
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e5) {
                    e = e5;
                    this = this;
                }
            } catch (SQLiteException e6) {
                e = e6;
                str4 = str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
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
        contentValues.put("origin", zzwVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzwVar.zzc.zza);
        zza(contentValues, AppMeasurementSdk.ConditionalUserProperty.VALUE, zzwVar.zzc.zza());
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzwVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzwVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzwVar.zzh));
        zzp();
        contentValues.put("timed_out_event", zzkw.zza((Parcelable) zzwVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzwVar.zzd));
        zzp();
        contentValues.put("triggered_event", zzkw.zza((Parcelable) zzwVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzwVar.zzc.zzb));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzwVar.zzj));
        zzp();
        contentValues.put("expired_event", zzkw.zza((Parcelable) zzwVar.zzk));
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("conditional_properties", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "conditional_properties", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict == -1) {
                zzr().zzf().zza("Failed to insert/update conditional user property (got -1)", zzez.zza(zzwVar.zza));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing conditional user property", zzez.zza(zzwVar.zza), e);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0173  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [com.google.android.gms.measurement.internal.zzw] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [com.google.android.gms.measurement.internal.zzw] */
    /* JADX WARN: Type inference failed for: r36v0, types: [com.google.android.gms.measurement.internal.zzad, com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzkl] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.android.gms.measurement.internal.zzgx] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.google.android.gms.measurement.internal.zzad, com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzki] */
    public final zzw zzd(String str, String str2) throws Throwable {
        ?? r16;
        ?? r6;
        ?? Query;
        int i;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {"origin", AppMeasurementSdk.ConditionalUserProperty.VALUE, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"};
            r16 = 7;
            String[] strArr2 = {str, str2};
            try {
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    i = 6;
                    r16 = 0;
                    Query = sQLiteDatabaseC_.query("conditional_properties", strArr, "app_id=? and name=?", strArr2, null, null, null);
                } else {
                    i = 6;
                    r16 = 0;
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    Query = SQLiteInstrumentation.query(sQLiteDatabaseC_, "conditional_properties", strArr, "app_id=? and name=?", strArr2, (String) null, (String) null, (String) null);
                }
                try {
                    try {
                        if (!Query.moveToFirst()) {
                            if (Query != 0) {
                                Query.close();
                            }
                            return r16;
                        }
                        String string = Query.getString(0);
                        this = this;
                        try {
                            Object objZza = this.zza(Query, 1);
                            str2 = str2;
                            try {
                                zzw zzwVar = new zzw(str, string, new zzkr(str2, Query.getLong(8), objZza, string), Query.getLong(i), Query.getInt(2) != 0, Query.getString(3), (zzao) this.zzg().zza(Query.getBlob(5), zzao.CREATOR), Query.getLong(4), (zzao) this.zzg().zza(Query.getBlob(7), zzao.CREATOR), Query.getLong(9), (zzao) this.zzg().zza(Query.getBlob(10), zzao.CREATOR));
                                if (Query.moveToNext()) {
                                    this.zzr().zzf().zza("Got multiple records for conditional property, expected one", zzez.zza(str), this.zzo().zzc(str2));
                                }
                                if (Query != 0) {
                                    Query.close();
                                }
                                return zzwVar;
                            } catch (SQLiteException e) {
                                e = e;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            str2 = str2;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        this = this;
                    }
                } catch (Throwable th) {
                    th = th;
                    r6 = Query;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
                str2 = str2;
            } catch (SQLiteException e4) {
                e = e4;
                r16 = r16;
                Query = r16;
            } catch (Throwable th2) {
                th = th2;
                r6 = r16;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } catch (SQLiteException e5) {
            e = e5;
            r16 = 0;
        } catch (Throwable th3) {
            th = th3;
            r16 = 0;
        }
        this.zzr().zzf().zza("Error querying conditional property", zzez.zza(str), this.zzo().zzc(str2), e);
        if (Query != 0) {
            Query.close();
        }
        return r16;
    }

    public final int zze(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {str, str2};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                return sQLiteDatabaseC_.delete("conditional_properties", "app_id=? and name=?", strArr);
            }
            SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
            return SQLiteInstrumentation.delete(sQLiteDatabaseC_, "conditional_properties", "app_id=? and name=?", strArr);
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting conditional property", zzez.zza(str), zzo().zzc(str2), e);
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

    /* JADX WARN: Code duplicated, block: B:46:0x017a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0181  */
    public final List<zzw> zza(String str, String[] strArr) throws Throwable {
        zzad zzadVar;
        Cursor cursor;
        Cursor cursorQuery;
        zzd();
        zzak();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                int i = 5;
                String[] strArr2 = {"app_id", "origin", AppMeasurementSdk.ConditionalUserProperty.NAME, AppMeasurementSdk.ConditionalUserProperty.VALUE, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"};
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    try {
                        cursorQuery = sQLiteDatabaseC_.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                    } catch (SQLiteException e) {
                        e = e;
                        cursor = null;
                        zzadVar = this;
                        try {
                            zzadVar.zzr().zzf().zza("Error querying conditional user property value", e);
                            List<zzw> listEmptyList = Collections.emptyList();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return listEmptyList;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "conditional_properties", strArr2, str, strArr, (String) null, (String) null, "rowid", "1001");
                }
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            while (true) {
                                if (arrayList.size() >= 1000) {
                                    zzr().zzf().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
                                    break;
                                }
                                String string = cursorQuery.getString(0);
                                String string2 = cursorQuery.getString(1);
                                String string3 = cursorQuery.getString(2);
                                zzadVar = this;
                                try {
                                    Object objZza = zzadVar.zza(cursorQuery, 3);
                                    boolean z = cursorQuery.getInt(4) != 0;
                                    String string4 = cursorQuery.getString(i);
                                    long j = cursorQuery.getLong(6);
                                    arrayList.add(new zzw(string, string2, new zzkr(string3, cursorQuery.getLong(10), objZza, string2), cursorQuery.getLong(8), z, string4, (zzao) zzadVar.zzg().zza(cursorQuery.getBlob(7), zzao.CREATOR), j, (zzao) zzadVar.zzg().zza(cursorQuery.getBlob(9), zzao.CREATOR), cursorQuery.getLong(11), (zzao) zzadVar.zzg().zza(cursorQuery.getBlob(12), zzao.CREATOR)));
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    i = 5;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    cursor = cursorQuery;
                                    zzadVar.zzr().zzf().zza("Error querying conditional user property value", e);
                                    List<zzw> listEmptyList2 = Collections.emptyList();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return listEmptyList2;
                                }
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } else if (cursorQuery != null) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    zzadVar = this;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (SQLiteException e4) {
            e = e4;
            zzadVar = this;
            cursor = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x02b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x02b2: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:83:0x02b2 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final zzf zzb(String str) {
        zzf zzfVar;
        Object obj;
        ?? r2;
        ?? Query;
        int i;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = new String[29];
                strArr[0] = "app_instance_id";
                strArr[1] = "gmp_app_id";
                strArr[2] = "resettable_device_id_hash";
                strArr[3] = "last_bundle_index";
                strArr[4] = "last_bundle_start_timestamp";
                strArr[5] = "last_bundle_end_timestamp";
                strArr[6] = "app_version";
                strArr[7] = "app_store";
                strArr[8] = "gmp_version";
                strArr[9] = "dev_cert_hash";
                zzfVar = null;
                try {
                    strArr[10] = "measurement_enabled";
                    strArr[11] = "day";
                    strArr[12] = "daily_public_events_count";
                    strArr[13] = "daily_events_count";
                    strArr[14] = "daily_conversions_count";
                    strArr[15] = "config_fetched_time";
                    strArr[16] = "failed_config_fetch_time";
                    strArr[17] = "app_version_int";
                    strArr[18] = "firebase_instance_id";
                    strArr[19] = "daily_error_events_count";
                    strArr[20] = "daily_realtime_events_count";
                    strArr[21] = "health_monitor_sample";
                    strArr[22] = "android_id";
                    strArr[23] = "adid_reporting_enabled";
                    strArr[24] = "ssaid_reporting_enabled";
                    strArr[25] = "admob_app_id";
                    strArr[26] = "dynamite_version";
                    strArr[27] = "safelisted_events";
                    strArr[28] = "ga_app_id";
                    String[] strArr2 = {str};
                    if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                        i = 5;
                        Query = sQLiteDatabaseC_.query("apps", strArr, "app_id=?", strArr2, null, null, null);
                    } else {
                        i = 5;
                        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                        Query = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                    }
                    try {
                        if (!Query.moveToFirst()) {
                            if (Query != 0) {
                                Query.close();
                            }
                            return null;
                        }
                        this = this;
                        try {
                            zzf zzfVar2 = new zzf(this.zza.zzs(), str);
                            zzfVar2.zza(Query.getString(0));
                            zzfVar2.zzb(Query.getString(1));
                            zzfVar2.zze(Query.getString(2));
                            zzfVar2.zzg(Query.getLong(3));
                            zzfVar2.zza(Query.getLong(4));
                            zzfVar2.zzb(Query.getLong(i));
                            zzfVar2.zzg(Query.getString(6));
                            zzfVar2.zzh(Query.getString(7));
                            zzfVar2.zzd(Query.getLong(8));
                            zzfVar2.zze(Query.getLong(9));
                            zzfVar2.zza(Query.isNull(10) || Query.getInt(10) != 0);
                            zzfVar2.zzj(Query.getLong(11));
                            zzfVar2.zzk(Query.getLong(12));
                            zzfVar2.zzl(Query.getLong(13));
                            zzfVar2.zzm(Query.getLong(14));
                            zzfVar2.zzh(Query.getLong(15));
                            zzfVar2.zzi(Query.getLong(16));
                            zzfVar2.zzc(Query.isNull(17) ? -2147483648L : Query.getInt(17));
                            zzfVar2.zzf(Query.getString(18));
                            zzfVar2.zzo(Query.getLong(19));
                            zzfVar2.zzn(Query.getLong(20));
                            zzfVar2.zzi(Query.getString(21));
                            if (!this.zzt().zza(zzaq.zzcl)) {
                                zzfVar2.zzp(Query.isNull(22) ? 0L : Query.getLong(22));
                            }
                            zzfVar2.zzb(Query.isNull(23) || Query.getInt(23) != 0);
                            zzfVar2.zzc(Query.isNull(24) || Query.getInt(24) != 0);
                            zzfVar2.zzc(Query.getString(25));
                            zzfVar2.zzf(Query.isNull(26) ? 0L : Query.getLong(26));
                            if (!Query.isNull(27)) {
                                zzfVar2.zza(Arrays.asList(Query.getString(27).split(",", -1)));
                            }
                            if (zzoe.zzb() && this.zzt().zze(str, zzaq.zzbn)) {
                                zzfVar2.zzd(Query.getString(28));
                            }
                            zzfVar2.zzb();
                            if (Query.moveToNext()) {
                                this.zzr().zzf().zza("Got multiple records for app, expected one. appId", zzez.zza(str));
                            }
                            if (Query != 0) {
                                Query.close();
                            }
                            return zzfVar2;
                        } catch (SQLiteException e) {
                            e = e;
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        this = this;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    Query = zzfVar;
                } catch (Throwable th) {
                    th = th;
                    r2 = zzfVar;
                    if (r2 != 0) {
                        r2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = obj;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            zzfVar = null;
        } catch (Throwable th3) {
            th = th3;
            zzfVar = null;
        }
        this.zzr().zzf().zza("Error querying app. appId", zzez.zza(str), e);
        if (Query != 0) {
            Query.close();
        }
        return zzfVar;
    }

    public final void zza(zzf zzfVar) {
        int iUpdate;
        long jInsertWithOnConflict;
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
                contentValues.put("safelisted_events", TextUtils.join(",", zzfVar.zzai()));
            }
        }
        if (zzoe.zzb() && zzt().zze(zzfVar.zzc(), zzaq.zzbn)) {
            contentValues.put("ga_app_id", zzfVar.zzg());
        }
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {zzfVar.zzc()};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iUpdate = sQLiteDatabaseC_.update("apps", contentValues, "app_id = ?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseC_, "apps", contentValues, "app_id = ?", strArr);
            }
            if (iUpdate == 0) {
                if (sQLiteDatabaseC_ instanceof SQLiteDatabase) {
                    SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_;
                    jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "apps", (String) null, contentValues, 5);
                } else {
                    jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("apps", null, contentValues, 5);
                }
                if (jInsertWithOnConflict == -1) {
                    zzr().zzf().zza("Failed to insert/update app (got -1). appId", zzez.zza(zzfVar.zzc()));
                }
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing app. appId", zzez.zza(zzfVar.zzc()), e);
        }
    }

    public final long zzc(String str) {
        int iDelete;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {str, String.valueOf(Math.max(0, Math.min(PlaybackException.CUSTOM_ERROR_CODE_BASE, zzt().zzb(str, zzaq.zzo))))};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete = sQLiteDatabaseC_.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
            }
            return iDelete;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error deleting over the limit events. appId", zzez.zza(str), e);
            return 0L;
        }
    }

    public final zzac zza(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return zza(j, str, 1L, false, false, z3, false, z5);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    public final zzac zza(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        String[] strArr = {str};
        zzac zzacVar = new zzac();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr2 = {"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"};
            String[] strArr3 = {str};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("apps", strArr2, "app_id=?", strArr3, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr2, "app_id=?", strArr3, (String) null, (String) null, (String) null);
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    zzr().zzi().zza("Not updating daily counts, app is not known. appId", zzez.zza(str));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return zzacVar;
                    }
                } else {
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
                    if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                        sQLiteDatabaseC_.update("apps", contentValues, "app_id=?", strArr);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_;
                        SQLiteInstrumentation.update(sQLiteDatabaseC_, "apps", contentValues, "app_id=?", strArr);
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return zzacVar;
                    }
                }
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzr().zzf().zza("Error updating daily counts. appId", zzez.zza(str), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return zzacVar;
    }

    public final byte[] zzd(String str) throws Throwable {
        Throwable th;
        Cursor cursor;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {"remote_config"};
            String[] strArr2 = {str};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("apps", strArr, "app_id=?", strArr2, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "apps", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
            }
            cursor = cursorQuery;
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    byte[] blob = cursor.getBlob(0);
                    if (cursor.moveToNext()) {
                        zzr().zzf().zza("Got multiple records for app config, expected one. appId", zzez.zza(str));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return blob;
                } catch (SQLiteException e) {
                    e = e;
                    zzr().zzf().zza("Error querying remote config. appId", zzez.zza(str), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        th = th2;
        cursor2 = cursor;
        if (cursor2 != null) {
            cursor2.close();
            throw th;
        }
        throw th;
    }

    public final boolean zza(com.google.android.gms.internal.measurement.zzcc.zzg zzgVar, boolean z) {
        long jInsert;
        zzd();
        zzak();
        Preconditions.checkNotNull(zzgVar);
        Preconditions.checkNotEmpty(zzgVar.zzx());
        Preconditions.checkState(zzgVar.zzk());
        zzv();
        long jCurrentTimeMillis = zzm().currentTimeMillis();
        if (zzgVar.zzl() < jCurrentTimeMillis - zzy.zzk() || zzgVar.zzl() > zzy.zzk() + jCurrentTimeMillis) {
            zzr().zzi().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzez.zza(zzgVar.zzx()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzgVar.zzl()));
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    jInsert = sQLiteDatabaseC_.insert("queue", null, contentValues);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    jInsert = SQLiteInstrumentation.insert(sQLiteDatabaseC_, "queue", (String) null, contentValues);
                }
                if (jInsert != -1) {
                    return true;
                }
                zzr().zzf().zza("Failed to insert bundle (got -1). appId", zzez.zza(zzgVar.zzx()));
                return false;
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error storing bundle. appId", zzez.zza(zzgVar.zzx()), e);
                return false;
            }
        } catch (IOException e2) {
            zzr().zzf().zza("Data loss. Failed to serialize bundle. appId", zzez.zza(zzgVar.zzx()), e2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    public final String d_() throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor2 = null;
        try {
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorRawQuery = sQLiteDatabaseC_.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select app_id from queue order by has_realtime desc, rowid asc limit 1;", (String[]) null);
            }
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
                String string = cursorRawQuery.getString(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return string;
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

    public final List<Pair<com.google.android.gms.internal.measurement.zzcc.zzg, Long>> zza(String str, int i, int i2) {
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorQuery = sQLiteDatabaseC_.query("queue", strArr, "app_id=?", strArr2, null, null, "rowid", strValueOf);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "queue", strArr, "app_id=?", strArr2, (String) null, (String) null, "rowid", strValueOf);
                }
                Cursor cursor2 = cursorQuery;
                if (!cursor2.moveToFirst()) {
                    List<Pair<com.google.android.gms.internal.measurement.zzcc.zzg, Long>> listEmptyList = Collections.emptyList();
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return listEmptyList;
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
                            com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar = (com.google.android.gms.internal.measurement.zzcc.zzg.zza) zzks.zza(com.google.android.gms.internal.measurement.zzcc.zzg.zzbf(), bArrZzb);
                            if (!cursor2.isNull(2)) {
                                zzaVar.zzi(cursor2.getInt(2));
                            }
                            length += bArrZzb.length;
                            arrayList.add(Pair.create((com.google.android.gms.internal.measurement.zzcc.zzg) ((com.google.android.gms.internal.measurement.zzib) zzaVar.zzv()), Long.valueOf(j)));
                        } catch (IOException e) {
                            zzr().zzf().zza("Failed to merge queued bundle. appId", zzez.zza(str), e);
                        }
                        if (!cursor2.moveToNext()) {
                            break;
                        }
                    } catch (IOException e2) {
                        zzr().zzf().zza("Failed to unzip queued bundle. appId", zzez.zza(str), e2);
                    }
                } while (length <= i2);
                if (cursor2 != null) {
                    cursor2.close();
                }
                return arrayList;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            zzr().zzf().zza("Error querying bundles. appId", zzez.zza(str), e3);
            List<Pair<com.google.android.gms.internal.measurement.zzcc.zzg, Long>> listEmptyList2 = Collections.emptyList();
            if (0 != 0) {
                cursor.close();
            }
            return listEmptyList2;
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
                    int iDelete = !(sQLiteDatabaseC_ instanceof SQLiteDatabase) ? sQLiteDatabaseC_.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseC_, "queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr);
                    if (iDelete > 0) {
                        zzr().zzx().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    final void zza(List<Long> list) {
        zzd();
        zzak();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzam()) {
            String strJoin = TextUtils.join(",", list);
            String string = new StringBuilder(String.valueOf(strJoin).length() + 2).append("(").append(strJoin).append(")").toString();
            if (zzb(new StringBuilder(String.valueOf(string).length() + 80).append("SELECT COUNT(1) FROM queue WHERE rowid IN ").append(string).append(" AND retry_count =  2147483647 LIMIT 1").toString(), (String[]) null) > 0) {
                zzr().zzi().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String string2 = new StringBuilder(String.valueOf(string).length() + 127).append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ").append(string).append(" AND (retry_count IS NULL OR retry_count < 2147483647)").toString();
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    sQLiteDatabaseC_.execSQL(string2);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseC_, string2);
                }
            } catch (SQLiteException e) {
                zzr().zzf().zza("Error incrementing retry count. error", e);
            }
        }
    }

    private final boolean zza(String str, int i, com.google.android.gms.internal.measurement.zzbu.zzb zzbVar) {
        long jInsertWithOnConflict;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (TextUtils.isEmpty(zzbVar.zzc())) {
            zzr().zzi().zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzez.zza(str), Integer.valueOf(i), String.valueOf(zzbVar.zza() ? Integer.valueOf(zzbVar.zzb()) : null));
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("event_filters", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "event_filters", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert event filter (got -1). appId", zzez.zza(str));
            return true;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing event filter. appId", zzez.zza(str), e);
            return false;
        }
    }

    private final boolean zza(String str, int i, com.google.android.gms.internal.measurement.zzbu.zze zzeVar) {
        long jInsertWithOnConflict;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (TextUtils.isEmpty(zzeVar.zzc())) {
            zzr().zzi().zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzez.zza(str), Integer.valueOf(i), String.valueOf(zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null));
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("property_filters", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "property_filters", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert property filter (got -1). appId", zzez.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing property filter. appId", zzez.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> zzf(String str, String str2) throws Throwable {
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "event_filters", strArr, "app_id=? AND event_name=?", strArr2, (String) null, (String) null, (String) null);
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> mapEmptyMap = Collections.emptyMap();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return mapEmptyMap;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbu.zzb zzbVar = (com.google.android.gms.internal.measurement.zzbu.zzb) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzbu.zzb.zza) zzks.zza(com.google.android.gms.internal.measurement.zzbu.zzb.zzl(), cursorQuery.getBlob(1))).zzv());
                        int i = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), arrayList);
                        }
                        arrayList.add(zzbVar);
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge filter. appId", zzez.zza(str), e);
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayMap;
            } catch (SQLiteException e2) {
                cursor = cursorQuery;
                sQLiteException = e2;
                try {
                    zzr().zzf().zza("Database error querying filters. appId", zzez.zza(str), sQLiteException);
                    if (!zznm.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> mapEmptyMap2 = Collections.emptyMap();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return mapEmptyMap2;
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

    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> zze(String str) {
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {"audience_id", "data"};
                String[] strArr2 = {str};
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorQuery = sQLiteDatabaseC_.query("event_filters", strArr, "app_id=?", strArr2, null, null, null);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "event_filters", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                }
                Cursor cursor2 = cursorQuery;
                if (!cursor2.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> mapEmptyMap = Collections.emptyMap();
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return mapEmptyMap;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbu.zzb zzbVar = (com.google.android.gms.internal.measurement.zzbu.zzb) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzbu.zzb.zza) zzks.zza(com.google.android.gms.internal.measurement.zzbu.zzb.zzl(), cursor2.getBlob(1))).zzv());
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
                        zzr().zzf().zza("Failed to merge filter. appId", zzez.zza(str), e);
                    }
                } while (cursor2.moveToNext());
                if (cursor2 != null) {
                    cursor2.close();
                }
                return arrayMap;
            } catch (SQLiteException e2) {
                zzr().zzf().zza("Database error querying filters. appId", zzez.zza(str), e2);
                Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> mapEmptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return mapEmptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:? A[SYNTHETIC] */
    final Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zze>> zzg(String str, String str2) throws Throwable {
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabaseC_.query("property_filters", strArr, "app_id=? AND property_name=?", strArr2, null, null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "property_filters", strArr, "app_id=? AND property_name=?", strArr2, (String) null, (String) null, (String) null);
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zze>> mapEmptyMap = Collections.emptyMap();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return mapEmptyMap;
                }
                do {
                    try {
                        com.google.android.gms.internal.measurement.zzbu.zze zzeVar = (com.google.android.gms.internal.measurement.zzbu.zze) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzbu.zze.zza) zzks.zza(com.google.android.gms.internal.measurement.zzbu.zze.zzi(), cursorQuery.getBlob(1))).zzv());
                        int i = cursorQuery.getInt(0);
                        List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), arrayList);
                        }
                        arrayList.add(zzeVar);
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge filter", zzez.zza(str), e);
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayMap;
            } catch (SQLiteException e2) {
                cursor = cursorQuery;
                sQLiteException = e2;
                try {
                    zzr().zzf().zza("Database error querying filters. appId", zzez.zza(str), sQLiteException);
                    if (!zznm.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zze>> mapEmptyMap2 = Collections.emptyMap();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return mapEmptyMap2;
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

    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        Map<Integer, List<Integer>> mapEmptyMap = Collections.emptyMap();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return mapEmptyMap;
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
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e) {
                    e = e;
                    zzr().zzf().zza("Database error querying scoped filters. appId", zzez.zza(str), e);
                    if (!zznm.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    Map<Integer, List<Integer>> mapEmptyMap2 = Collections.emptyMap();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return mapEmptyMap2;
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
                if (num == null || !(num instanceof Integer)) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String strJoin = TextUtils.join(",", arrayList);
            String string = new StringBuilder(String.valueOf(strJoin).length() + 2).append("(").append(strJoin).append(")").toString();
            String string2 = new StringBuilder(String.valueOf(string).length() + 140).append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ").append(string).append(" order by rowid desc limit -1 offset ?)").toString();
            String[] strArr = {str, Integer.toString(iMax)};
            return (!(sQLiteDatabaseC_ instanceof SQLiteDatabase) ? sQLiteDatabaseC_.delete("audience_filter_values", string2, strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseC_, "audience_filter_values", string2, strArr)) > 0;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Database error querying filters. appId", zzez.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00e7: MOVE (r8 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:50:0x00e6 */
    final Map<Integer, com.google.android.gms.internal.measurement.zzcc.zzi> zzg(String str) throws Throwable {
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorQuery = sQLiteDatabaseC_.query("audience_filter_values", strArr, "app_id=?", strArr2, null, null, null);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseC_, "audience_filter_values", strArr, "app_id=?", strArr2, (String) null, (String) null, (String) null);
                }
                cursor = cursorQuery;
                try {
                    if (!cursor.moveToFirst()) {
                        if (!zznm.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        }
                        Map<Integer, com.google.android.gms.internal.measurement.zzcc.zzi> mapEmptyMap = Collections.emptyMap();
                        if (cursor != null) {
                            cursor.close();
                        }
                        return mapEmptyMap;
                    }
                    ArrayMap arrayMap = new ArrayMap();
                    do {
                        int i = cursor.getInt(0);
                        try {
                            arrayMap.put(Integer.valueOf(i), (com.google.android.gms.internal.measurement.zzcc.zzi) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzcc.zzi.zza) zzks.zza(com.google.android.gms.internal.measurement.zzcc.zzi.zzi(), cursor.getBlob(1))).zzv()));
                        } catch (IOException e) {
                            zzr().zzf().zza("Failed to merge filter results. appId, audienceId, error", zzez.zza(str), Integer.valueOf(i), e);
                        }
                    } while (cursor.moveToNext());
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzr().zzf().zza("Database error querying filter results. appId", zzez.zza(str), e);
                    if (!zznm.zzb() || !zzt().zze(str, zzaq.zzcs)) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    Map<Integer, com.google.android.gms.internal.measurement.zzcc.zzi> mapEmptyMap2 = Collections.emptyMap();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return mapEmptyMap2;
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

    protected final long zzh(String str, String str2) {
        int iUpdate;
        long jInsertWithOnConflict;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzd();
        zzak();
        SQLiteDatabase sQLiteDatabaseC_ = c_();
        sQLiteDatabaseC_.beginTransaction();
        long j = 0;
        try {
            try {
                long jZza = zza(new StringBuilder(String.valueOf(str2).length() + 32).append("select ").append(str2).append(" from app2 where app_id=?").toString(), new String[]{str}, -1L);
                if (jZza == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                        jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("app2", null, contentValues, 5);
                    } else {
                        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                        jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "app2", (String) null, contentValues, 5);
                    }
                    if (jInsertWithOnConflict == -1) {
                        zzr().zzf().zza("Failed to insert column (got -1). appId", zzez.zza(str), str2);
                        return -1L;
                    }
                    jZza = 0;
                    zzr().zzf().zza("Error inserting column. appId", zzez.zza(str), str2, e);
                    return j;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put(str2, Long.valueOf(1 + jZza));
                    String[] strArr = {str};
                    if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                        iUpdate = sQLiteDatabaseC_.update("app2", contentValues2, "app_id = ?", strArr);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_;
                        iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseC_, "app2", contentValues2, "app_id = ?", strArr);
                    }
                    if (iUpdate == 0) {
                        zzr().zzf().zza("Failed to update column (got 0). appId", zzez.zza(str), str2);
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

    public final long zza(com.google.android.gms.internal.measurement.zzcc.zzg zzgVar) throws IOException {
        zzd();
        zzak();
        Preconditions.checkNotNull(zzgVar);
        Preconditions.checkNotEmpty(zzgVar.zzx());
        byte[] bArrZzbi = zzgVar.zzbi();
        long jZza = zzg().zza(bArrZzbi);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzgVar.zzx());
        contentValues.put("metadata_fingerprint", Long.valueOf(jZza));
        contentValues.put(TtmlNode.TAG_METADATA, bArrZzbi);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                sQLiteDatabaseC_.insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jZza;
            }
            SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
            SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "raw_events_metadata", (String) null, contentValues, 4);
            return jZza;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing raw event metadata. appId", zzez.zza(zzgVar.zzx()), e);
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

    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    public final String zza(long j) throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            String[] strArr = {String.valueOf(j)};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorRawQuery = sQLiteDatabaseC_.rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr);
            }
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    zzr().zzx().zza("No expired configs for apps with pending events");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
                String string = cursorRawQuery.getString(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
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
            SQLiteDatabase sQLiteDatabaseC_ = c_();
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                cursorRawQuery = sQLiteDatabaseC_.rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select rowid from raw_events order by rowid desc limit 1;", (String[]) null);
            }
            if (cursorRawQuery.moveToFirst()) {
                return cursorRawQuery.getLong(0);
            }
            return -1L;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error querying raw events", e);
            return -1L;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x009d: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:35:0x009d */
    public final Pair<com.google.android.gms.internal.measurement.zzcc.zzc, Long> zza(String str, Long l) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        zzd();
        zzak();
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseC_ = c_();
                String[] strArr = {str, String.valueOf(l)};
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzr().zzx().zza("Main event not found");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    try {
                        Pair<com.google.android.gms.internal.measurement.zzcc.zzc, Long> pairCreate = Pair.create((com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzcc.zzc.zza) zzks.zza(com.google.android.gms.internal.measurement.zzcc.zzc.zzj(), cursorRawQuery.getBlob(0))).zzv()), Long.valueOf(cursorRawQuery.getLong(1)));
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return pairCreate;
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to merge main event. appId, eventId", zzez.zza(str), l, e);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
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

    public final boolean zza(String str, Long l, long j, com.google.android.gms.internal.measurement.zzcc.zzc zzcVar) {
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("main_event_params", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "main_event_params", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert complex main event (got -1). appId", zzez.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing complex main event. appId", zzez.zza(str), e);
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsertWithOnConflict = sQLiteDatabaseC_.insertWithOnConflict("default_event_params", null, contentValues, 5);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_, "default_event_params", (String) null, contentValues, 5);
            }
            if (jInsertWithOnConflict != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert default event parameters (got -1). appId", zzez.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing default event parameters. appId", zzez.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00e2: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:50:0x00e2 */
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    cursorRawQuery = sQLiteDatabaseC_.rawQuery("select parameters from default_event_params where app_id=?", strArr);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseC_, "select parameters from default_event_params where app_id=?", strArr);
                }
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        zzr().zzx().zza("Default event parameters not found");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.zzcc.zzc zzcVar = (com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzcc.zzc.zza) zzks.zza(com.google.android.gms.internal.measurement.zzcc.zzc.zzj(), cursorRawQuery.getBlob(0))).zzv());
                        zzg();
                        List<com.google.android.gms.internal.measurement.zzcc.zze> listZza = zzcVar.zza();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.zzcc.zze zzeVar : listZza) {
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
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return bundle;
                    } catch (IOException e) {
                        zzr().zzf().zza("Failed to retrieve default event parameters. appId", zzez.zza(str), e);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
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
        long jInsert;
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
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                jInsert = sQLiteDatabaseC_.insert("raw_events", null, contentValues);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                jInsert = SQLiteInstrumentation.insert(sQLiteDatabaseC_, "raw_events", (String) null, contentValues);
            }
            if (jInsert != -1) {
                return true;
            }
            zzr().zzf().zza("Failed to insert raw event (got -1). appId", zzez.zza(zzalVar.zza));
            return false;
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error storing raw event. appId", zzez.zza(zzalVar.zza), e);
            return false;
        }
    }

    final void zza(String str, List<com.google.android.gms.internal.measurement.zzbu.zza> list) {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(list);
        for (int i = 0; i < list.size(); i++) {
            com.google.android.gms.internal.measurement.zzbu.zza.C0009zza c0009zzaZzbl = list.get(i).zzbl();
            if (c0009zzaZzbl.zzb() != 0) {
                for (int i2 = 0; i2 < c0009zzaZzbl.zzb(); i2++) {
                    com.google.android.gms.internal.measurement.zzbu.zzb.zza zzaVarZzbl = c0009zzaZzbl.zzb(i2).zzbl();
                    com.google.android.gms.internal.measurement.zzbu.zzb.zza zzaVar = (com.google.android.gms.internal.measurement.zzbu.zzb.zza) ((com.google.android.gms.internal.measurement.zzib.zza) zzaVarZzbl.clone());
                    String strZzb = zzhb.zzb(zzaVarZzbl.zza());
                    if (strZzb != null) {
                        zzaVar.zza(strZzb);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    for (int i3 = 0; i3 < zzaVarZzbl.zzb(); i3++) {
                        com.google.android.gms.internal.measurement.zzbu.zzc zzcVarZza = zzaVarZzbl.zza(i3);
                        String strZza = zzha.zza(zzcVarZza.zzh());
                        if (strZza != null) {
                            zzaVar.zza(i3, (com.google.android.gms.internal.measurement.zzbu.zzc) ((com.google.android.gms.internal.measurement.zzib) zzcVarZza.zzbl().zza(strZza).zzv()));
                            z2 = true;
                        }
                    }
                    if (z2) {
                        c0009zzaZzbl = c0009zzaZzbl.zza(i2, zzaVar);
                        list.set(i, (com.google.android.gms.internal.measurement.zzbu.zza) ((com.google.android.gms.internal.measurement.zzib) c0009zzaZzbl.zzv()));
                    }
                }
            }
            if (c0009zzaZzbl.zza() != 0) {
                for (int i4 = 0; i4 < c0009zzaZzbl.zza(); i4++) {
                    com.google.android.gms.internal.measurement.zzbu.zze zzeVarZza = c0009zzaZzbl.zza(i4);
                    String strZza2 = zzhd.zza(zzeVarZza.zzc());
                    if (strZza2 != null) {
                        c0009zzaZzbl = c0009zzaZzbl.zza(i4, zzeVarZza.zzbl().zza(strZza2));
                        list.set(i, (com.google.android.gms.internal.measurement.zzbu.zza) ((com.google.android.gms.internal.measurement.zzib) c0009zzaZzbl.zzv()));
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
            if (sQLiteDatabaseC_2 instanceof SQLiteDatabase) {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_2;
                SQLiteInstrumentation.delete(sQLiteDatabaseC_2, "property_filters", "app_id=?", strArr);
            } else {
                sQLiteDatabaseC_2.delete("property_filters", "app_id=?", strArr);
            }
            String[] strArr2 = {str};
            if (sQLiteDatabaseC_2 instanceof SQLiteDatabase) {
                SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_2;
                SQLiteInstrumentation.delete(sQLiteDatabaseC_2, "event_filters", "app_id=?", strArr2);
            } else {
                sQLiteDatabaseC_2.delete("event_filters", "app_id=?", strArr2);
            }
            for (com.google.android.gms.internal.measurement.zzbu.zza zzaVar2 : list) {
                zzak();
                zzd();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzaVar2);
                if (!zzaVar2.zza()) {
                    zzr().zzi().zza("Audience with no ID. appId", zzez.zza(str));
                } else {
                    int iZzb = zzaVar2.zzb();
                    Iterator<com.google.android.gms.internal.measurement.zzbu.zzb> it = zzaVar2.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zza()) {
                                zzr().zzi().zza("Event filter with no ID. Audience definition ignored. appId, audienceId", zzez.zza(str), Integer.valueOf(iZzb));
                                break;
                            }
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.zzbu.zze> it2 = zzaVar2.zzc().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().zza()) {
                                        zzr().zzi().zza("Property filter with no ID. Audience definition ignored. appId, audienceId", zzez.zza(str), Integer.valueOf(iZzb));
                                        break;
                                    }
                                } else {
                                    Iterator<com.google.android.gms.internal.measurement.zzbu.zzb> it3 = zzaVar2.zze().iterator();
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
                                        Iterator<com.google.android.gms.internal.measurement.zzbu.zze> it4 = zzaVar2.zzc().iterator();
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
                                        if (sQLiteDatabaseC_3 instanceof SQLiteDatabase) {
                                            SQLiteDatabase sQLiteDatabase3 = sQLiteDatabaseC_3;
                                            SQLiteInstrumentation.delete(sQLiteDatabaseC_3, "property_filters", "app_id=? and audience_id=?", strArr3);
                                        } else {
                                            sQLiteDatabaseC_3.delete("property_filters", "app_id=? and audience_id=?", strArr3);
                                        }
                                        String[] strArr4 = {str, String.valueOf(iZzb)};
                                        if (sQLiteDatabaseC_3 instanceof SQLiteDatabase) {
                                            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabaseC_3;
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
            for (com.google.android.gms.internal.measurement.zzbu.zza zzaVar3 : list) {
                arrayList.add(zzaVar3.zza() ? Integer.valueOf(zzaVar3.zzb()) : null);
            }
            zzb(str, arrayList);
            sQLiteDatabaseC_.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseC_.endTransaction();
        }
    }

    private final boolean zzam() {
        return zzn().getDatabasePath("google_app_measurement.db").exists();
    }
}
